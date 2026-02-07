import java.util.ArrayList;
import java.util.List;

public class Workshop  < T extends Car > {
    private final int maxCars;
    private final List<T> cars;
    private final String brandCar;

    public Workshop(String brandCar, int maxCars) {
        this.brandCar = brandCar;
        this.maxCars = maxCars;
        this.cars = new ArrayList<>();
    }

    public void addCar(T car) {
        if (cars.size() < maxCars) {
            cars.add(car);
        } else {
            System.out.println("Workshop is full!");
        }
    }

    public T removeCar() {
        if (!cars.isEmpty()) {
            T car = cars.remove(cars.size() - 1);
            System.out.println(car.getModelName() + "removed from" + brandCar + "workshop.");
            return car;
        }
        System.out.println("No cars to remove!");
        return null;
    }

    public int getNumberOfCars() {
        return cars.size();
    }

    public List<T> getCars() {
        return new ArrayList<>(cars);
    }

    public String getBrandCar() {
        return brandCar;
    }

    public int getMaxCars() {
        return maxCars;
    }

}


