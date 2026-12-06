package kinetic.exception;

public class BodyNotFoundException extends Exception {

    public BodyNotFoundException(String name) {
        super("Тело с названием '" + name + "' не найдено");
    }
}
