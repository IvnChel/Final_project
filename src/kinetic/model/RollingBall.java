package kinetic.model;

import kinetic.exception.InvalidBodyException;

import java.util.Objects;

public class RollingBall extends Body {
    private static final double ROLLING_COEFFICIENT = 0.7;

    private final double radius;

    public RollingBall(String name, double mass, double speed, double radius) {
        super(name, mass, speed);
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new InvalidBodyException("Радиус должен быть строго больше нуля");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public BodyType getType() {
        return BodyType.ROLLING_BALL;
    }

    @Override
    public double[] getExtraValues() {
        return new double[]{radius};
    }

    @Override
    public double kineticEnergy() {
        return ROLLING_COEFFICIENT * getMass() * getSpeed() * getSpeed();
    }

    @Override
    public String toString() {
        return String.format("RollingBall{name='%s', mass=%.2f кг, speed=%.2f м/с, radius=%.2f м}",
                getName(), getMass(), getSpeed(), radius);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(radius, ((RollingBall) o).radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
