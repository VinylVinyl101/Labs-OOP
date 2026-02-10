import java.awt.*;

public class Scania extends Car {
    private final Ramp flak;

    public Scania() {
        super(2, 770, Color.GREEN, "Scania");
        flak = new Ramp(RampMode.Angle_based, 70);
    }


    public double getFlakAngle() {
        return flak.getAngle();
    }

    public void raiseFlak(double angle) {
        if (getCurrentSpeed() != 0) return;
        flak.raise(angle);
    }

    public void lowerFlak(double angle) {
        if (getCurrentSpeed() != 0) return;
        flak.lower(angle);
    }

    public void raiseFlak() {
        raiseFlak(1);
    }

    public void lowerFlak() {
        lowerFlak(1);
    }

    @Override
    public void startEngine() {
        if (flak.isDown()) super.startEngine();
    }

    @Override
    public void gas(double amount) {
        if (flak.isDown()) super.gas(amount);
    }

    @Override
    protected double speedFactor() {
        return getEnginePower() * 0.01;
    }

}
