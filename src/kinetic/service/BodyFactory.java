package kinetic.service;

import kinetic.exception.InvalidBodyException;
import kinetic.model.Body;
import kinetic.model.BodyType;
import kinetic.model.Car;
import kinetic.model.RollingBall;

public class BodyFactory {

    public Body create(BodyType type, String name, double mass, double speed, double... extras) {
        if (extras.length != type.getExtraFields().size()) {
            throw new InvalidBodyException("Неверное число дополнительных параметров для типа " + type.getTitle());
        }
        return switch (type) {
            case BODY -> new Body(name, mass, speed);
            case CAR -> new Car(name, mass, speed, toInt(extras[0]), extras[1]);
            case ROLLING_BALL -> new RollingBall(name, mass, speed, extras[0]);
        };
    }

    private int toInt(double value) {
        if (value != Math.rint(value) || Math.abs(value) > Integer.MAX_VALUE) {
            throw new InvalidBodyException("Ожидалось целое число, получено " + value);
        }
        return (int) value;
    }
}
