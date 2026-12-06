package kinetic.storage;

import kinetic.exception.StorageException;
import kinetic.model.Body;
import kinetic.model.BodyType;
import kinetic.service.BodyFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BodyFileStorage {
    private static final String SEPARATOR = ";";
    private static final int FIXED_COLUMNS = 4;

    private final BodyFactory factory;

    public BodyFileStorage(BodyFactory factory) {
        this.factory = factory;
    }

    public void save(Path path, List<Body> bodies) throws StorageException {
        List<String> lines = new ArrayList<>();
        for (Body body : bodies) {
            lines.add(toLine(body));
        }
        try {
            Files.write(path, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new StorageException("Не удалось записать файл " + path, e);
        }
    }

    public List<Body> load(Path path) throws StorageException {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new StorageException("Не удалось прочитать файл " + path, e);
        }
        List<Body> bodies = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            if (!lines.get(i).isBlank()) {
                bodies.add(parseLine(lines.get(i), i + 1));
            }
        }
        return bodies;
    }

    private String toLine(Body body) throws StorageException {
        if (body.getName().contains(SEPARATOR)) {
            throw new StorageException("Название содержит недопустимый символ '" + SEPARATOR + "': " + body.getName());
        }
        List<String> parts = new ArrayList<>();
        parts.add(body.getType().name());
        parts.add(body.getName());
        parts.add(String.valueOf(body.getMass()));
        parts.add(String.valueOf(body.getSpeed()));
        for (double extra : body.getExtraValues()) {
            parts.add(String.valueOf(extra));
        }
        return String.join(SEPARATOR, parts);
    }

    private Body parseLine(String line, int lineNumber) throws StorageException {
        String[] parts = line.split(SEPARATOR, -1);
        if (parts.length < FIXED_COLUMNS) {
            throw new StorageException("Строка " + lineNumber + ": слишком мало полей");
        }
        try {
            BodyType type = BodyType.valueOf(parts[0]);
            double mass = Double.parseDouble(parts[2]);
            double speed = Double.parseDouble(parts[3]);
            double[] extras = Arrays.stream(parts, FIXED_COLUMNS, parts.length)
                    .mapToDouble(Double::parseDouble)
                    .toArray();
            return factory.create(type, parts[1], mass, speed, extras);
        } catch (IllegalArgumentException e) {
            throw new StorageException("Строка " + lineNumber + ": " + e.getMessage(), e);
        }
    }
}
