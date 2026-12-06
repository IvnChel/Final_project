package kinetic.service;

import kinetic.exception.BodyNotFoundException;
import kinetic.exception.InvalidBodyException;
import kinetic.model.Body;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BodyRepository {
    private final Map<String, Body> bodies = new LinkedHashMap<>();

    public void add(Body body) {
        if (bodies.putIfAbsent(toKey(body.getName()), body) != null) {
            throw new InvalidBodyException("Тело с названием '" + body.getName() + "' уже существует");
        }
    }

    public Body findByName(String name) throws BodyNotFoundException {
        Body body = bodies.get(toKey(name));
        if (body == null) {
            throw new BodyNotFoundException(name);
        }
        return body;
    }

    public void remove(String name) throws BodyNotFoundException {
        if (bodies.remove(toKey(name)) == null) {
            throw new BodyNotFoundException(name);
        }
    }

    public void replaceAll(List<Body> newBodies) {
        Map<String, Body> loaded = new LinkedHashMap<>();
        for (Body body : newBodies) {
            if (loaded.putIfAbsent(toKey(body.getName()), body) != null) {
                throw new InvalidBodyException("Повторяющееся название: '" + body.getName() + "'");
            }
        }
        bodies.clear();
        bodies.putAll(loaded);
    }

    public List<Body> getAll() {
        return List.copyOf(bodies.values());
    }

    public boolean isEmpty() {
        return bodies.isEmpty();
    }

    private String toKey(String name) {
        return name.trim().toLowerCase();
    }
}
