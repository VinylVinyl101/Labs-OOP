import java.awt.*;

public class Scania extends Car {
    private double flakAngle;

    public Scania() {
        super(2, 770, Color.GREEN, "Scania");
        this.flakAngle = 0;
    }


    public double getFlakAngle() {
        return flakAngle;
    }

    public void raiseFlak(double angle) {
        if (getCurrentSpeed() != 0) throw new IllegalArgumentException("Cannot adjust flak while moving");
        if (angle < 0) throw new IllegalArgumentException("Angle must be positive");
        flakAngle = Math.min(flakAngle + angle,70);
    }

    public void lowerFlak(double angle) {
        if (getCurrentSpeed() != 0) throw new IllegalArgumentException("Cannot adjust flak while moving");
        if (angle < 0) throw new IllegalArgumentException("Angle must be positive");
        flakAngle = Math.max(flakAngle - angle,0);
    }

    @Override
    public void startEngine() {
        if (flakAngle == 0) {
            super.startEngine();
        }
    }

    @Override
    public void gas(double amount) {
        if (flakAngle == 0) {
            super.gas(amount);
        }
    }

    @Override
    public void move() {
        if (flakAngle == 0) {
            super.move();
        }
    }

    @Override
    protected double speedFactor() {
        return getEnginePower() * 0.01;
    }

}
