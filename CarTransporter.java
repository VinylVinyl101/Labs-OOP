import java.awt.*;
import java.util.Stack;

public class CarTransporter extends Car {
    private boolean rampDown;       //true when ramp is down, false otherwise
    private final int maxCars;
    private final Stack <Car> loadedCars;    // stack for last in, first out
    private static final double LOAD_DISTANCE = 5.0;   // max distance for a car to be loaded

    public CarTransporter() {
        super(2, 1200,Color.DARK_GRAY, "AKFS Mercedes Atego Enclosed Vehicle Transporter");
        this.rampDown = false;
        this.maxCars = 2;
        this.loadedCars = new Stack<>();

    }

    public void raiseRamp() {
        if (getCurrentSpeed() == 0) {
            rampDown = false;
        }
    }

    public void lowerRamp() {
        if (getCurrentSpeed() == 0) {
            rampDown = true;
        }
    }

    public boolean getRampDown() {
        return rampDown;
    }

    public void loadCar(Car car) {
        if (!rampDown) return;
        if (loadedCars.size() >= maxCars) return;
        if (car == this) return;
        if (car instanceof CarTransporter) return;
        if (!isCloseEnough(car)) return;

        loadedCars.push(car);
        car.setX(getX());
        car.setY(getY());
    }

    public Car unloadCar() {
        if (rampDown && !loadedCars.isEmpty()) {
            Car car =  loadedCars.pop();

            car.setX(getX());
            car.setY(getY() -1);

            return car;
        }
        return null;
    }

    @Override
    public void move() {
        if (!rampDown) {
            super.move();

            for (Car car: loadedCars) {
                car.setX(getX());
                car.setY(getY());
            }
        }
    }

    @Override
    protected double speedFactor() {
        return getEnginePower() * 0.01;
    }

    private boolean isCloseEnough(Car car) {
        double distance = Math.hypot(getX() - car.getX(), getY() - car.getY());
        return distance < LOAD_DISTANCE;
    }
}