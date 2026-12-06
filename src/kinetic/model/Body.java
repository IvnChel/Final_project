package kinetic.model;

import kinetic.exception.InvalidBodyException;

import java.util.Objects;

public class Body {
    private final String name;
    private final double mass;
    private final double speed;

    public Body(String name, double mass, double speed) {
        if (name == null || name.isBlank()) {
            throw new InvalidBodyException("Название не может быть пустым");
        }
        if (!Double.isFinite(mass) || mass <= 0) {
            throw new InvalidBodyException("Масса должна быть строго больше нуля");
        }
        if (!Double.isFinite(speed) || speed < 0) {
            throw new InvalidBodyException("Скорость не может быть отрицательной");
        }
        this.name = name;
        this.mass = mass;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getSpeed() {
        return speed;
    }

    public BodyType getType() {
        return BodyType.BODY;
    }

    public double[] getExtraValues() {
        return new double[0];
    }

    public double kineticEnergy() {
        return mass * speed * speed / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Body{name='%s', mass=%.2f кг, speed=%.2f м/с}", name, mass, speed);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Body other = (Body) o;
        return Double.compare(mass, other.mass) == 0
                && Double.compare(speed, other.speed) == 0
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mass, speed);
    }
}
