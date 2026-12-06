package kinetic.ui;

import kinetic.exception.BodyNotFoundException;
import kinetic.exception.InvalidBodyException;
import kinetic.exception.StorageException;
import kinetic.model.Body;
import kinetic.model.BodyType;
import kinetic.model.ExtraField;
import kinetic.service.BodyFactory;
import kinetic.service.BodyRepository;
import kinetic.service.EnergyCalculator;
import kinetic.storage.BodyFileStorage;

import java.nio.file.Path;
import java.util.List;
import java.util.NoSuchElementException;

public class ConsoleMenu {
    private static final String DEFAULT_FILE = "bodies.csv";
    private static final String NAME_SEPARATOR = ";";
    private static final int EXIT_CHOICE = 0;
    private static final int MAX_CHOICE = 8;

    private final BodyRepository repository;
    private final BodyFactory factory;
    private final EnergyCalculator calculator;
    private final BodyFileStorage storage;
    private final ConsoleInputReader reader;
    private final ConsolePrinter printer;

    public ConsoleMenu(BodyRepository repository, BodyFactory factory, EnergyCalculator calculator,
                       BodyFileStorage storage, ConsoleInputReader reader, ConsolePrinter printer) {
        this.repository = repository;
        this.factory = factory;
        this.calculator = calculator;
        this.storage = storage;
        this.reader = reader;
        this.printer = printer;
    }

    public void run() {
        try {
            boolean running = true;
            while (running) {
                printer.printMenu();
                running = handleChoice(reader.readChoice("Выберите пункт: ", EXIT_CHOICE, MAX_CHOICE));
            }
        } catch (NoSuchElementException e) {
            printer.println("Ввод завершён");
        }
        printer.println("До свидания!");
    }

    private boolean handleChoice(int choice) {
        switch (choice) {
            case 1 -> addBody();
            case 2 -> printer.printBodies(repository.getAll());
            case 3 -> findBody();
            case 4 -> removeBody();
            case 5 -> showTotals();
            case 6 -> printer.printRanking(calculator.buildRanking(repository.getAll()));
            case 7 -> saveToFile();
            case 8 -> loadFromFile();
            default -> {
                return false;
            }
        }
        return true;
    }

    private void addBody() {
        BodyType type = chooseType();
        String name = readName("Название: ");
        double mass = reader.readDouble("Масса, кг: ", value -> value > 0,
                "Масса должна быть строго больше нуля");
        double speed = reader.readDouble("Скорость, м/с: ", value -> value >= 0,
                "Скорость не может быть отрицательной");
        double[] extras = readExtras(type);
        try {
            Body body = factory.create(type, name, mass, speed, extras);
            repository.add(body);
            printer.println("Добавлено: " + body);
        } catch (InvalidBodyException e) {
            printer.printError(e.getMessage());
        }
    }

    private BodyType chooseType() {
        printer.printTypes();
        int choice = reader.readChoice("Выберите тип: ", 1, BodyType.values().length);
        return BodyType.values()[choice - 1];
    }

    private double[] readExtras(BodyType type) {
        List<ExtraField> fields = type.getExtraFields();
        double[] extras = new double[fields.size()];
        for (int i = 0; i < extras.length; i++) {
            extras[i] = readExtra(fields.get(i));
        }
        return extras;
    }

    private double readExtra(ExtraField field) {
        if (field.integer()) {
            return reader.readInt(field.prompt(), value -> value >= 0,
                    "Введите целое число не меньше нуля");
        }
        return reader.readDouble(field.prompt(), value -> value > 0,
                "Значение должно быть строго больше нуля");
    }

    private void findBody() {
        try {
            printer.printBody(repository.findByName(readName("Название для поиска: ")));
        } catch (BodyNotFoundException e) {
            printer.printError(e.getMessage());
        }
    }

    private void removeBody() {
        try {
            repository.remove(readName("Название для удаления: "));
            printer.println("Тело удалено");
        } catch (BodyNotFoundException e) {
            printer.printError(e.getMessage());
        }
    }

    private void showTotals() {
        List<Body> bodies = repository.getAll();
        calculator.findMaxEnergy(bodies).ifPresentOrElse(
                maxBody -> printer.printTotals(calculator.totalEnergy(bodies), maxBody),
                () -> printer.println("Список пуст"));
    }

    private void saveToFile() {
        try {
            Path path = readPath();
            storage.save(path, repository.getAll());
            printer.println("Сохранено в " + path);
        } catch (StorageException e) {
            printer.printError(e.getMessage());
        }
    }

    private void loadFromFile() {
        try {
            Path path = readPath();
            repository.replaceAll(storage.load(path));
            printer.println("Загружено из " + path);
        } catch (StorageException | InvalidBodyException e) {
            printer.printError(e.getMessage());
        }
    }

    private String readName(String prompt) {
        return reader.readLine(prompt,
                value -> !value.isBlank() && !value.contains(NAME_SEPARATOR),
                "Название не должно быть пустым и содержать '" + NAME_SEPARATOR + "'");
    }

    private Path readPath() {
        String input = reader.readLine("Файл (Enter - " + DEFAULT_FILE + "): ", value -> true, "");
        return Path.of(input.isEmpty() ? DEFAULT_FILE : input);
    }
}
