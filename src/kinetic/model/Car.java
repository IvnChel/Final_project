package kinetic.model;

import kinetic.exception.InvalidBodyException;

import java.util.Objects;

public class Car extends Body {
    private final int passengers;
    private final double passengerMass;

    public Car(String name, double mass, double speed, int passengers, double passengerMass) {
        super(name, mass, speed);
        if (passengers < 0) {
            throw new InvalidBodyException("Число пассажиров не может быть отрицательным");
        }
        if (!Double.isFinite(passengerMass) || passengerMass <= 0) {
            throw new InvalidBodyException("Масса пассажира должна быть больше нуля");
        }
        this.passengers = passengers;
        this.passengerMass = passengerMass;
    }

    public int getPassengers() {
        return passengers;
    }

    public double getPassengerMass() {
        return passengerMass;
    }

    @Override
    public BodyType getType() {
        return BodyType.CAR;
    }

    @Override
    public double[] getExtraValues() {
        return new double[]{passengers, passengerMass};
    }

    @Override
    public double kineticEnergy() {
        double totalMass = getMass() + passengers * passengerMass;
        return totalMass * getSpeed() * getSpeed() / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Car{name='%s', mass=%.2f кг, speed=%.2f м/с, passengers=%d, passengerMass=%.2f кг}",
                getName(), getMass(), getSpeed(), passengers, passengerMass);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o)
                && passengers == ((Car) o).passengers
                && Double.compare(passengerMass, ((Car) o).passengerMass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), passengers, passengerMass);
    }
}
