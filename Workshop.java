import java.util.ArrayList;
import java.util.List;

public class Workshop<T extends Car> {
    private final int maxCars;
    private final List<T> cars;

    public Workshop(int maxCars) {
        this.maxCars = maxCars;
        this.cars = new ArrayList<>();
    }

    public void addCar(T car) {
        if (cars.size() >= maxCars) {
            throw new IllegalArgumentException("Workshop is full!");
        }
        cars.add(car);
    }

    public T removeCar() {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("No cars to remove!");
        }
        return cars.remove(cars.size() - 1);
    }

    public int getNumberOfCars() {
        return cars.size();
    }

    public boolean isFull() {
        return cars.size() >= maxCars;
    }

    public boolean isEmpty() {
        return cars.isEmpty();
    }

    public int getMaxCars() {
        return maxCars;
    }
}
