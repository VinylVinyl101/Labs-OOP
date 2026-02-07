public class Main {
    public static void main(String[] args) {

        Workshop<Volvo240> volvoWorkshop = new Workshop<>("Volvo", 3);
        volvoWorkshop.addCar(new Volvo240());
        volvoWorkshop.addCar(new Volvo240());

        System.out.println("Current number of cars: " + volvoWorkshop.getNumberOfCars());
        Volvo240 v = volvoWorkshop.removeCar();
        System.out.println("Current number of cars after removal: " + volvoWorkshop.getNumberOfCars());

        Workshop<Saab95> saab95Workshop = new Workshop<>("Saab", 4);
        saab95Workshop.addCar(new Saab95());
        saab95Workshop.addCar(new Saab95());
        saab95Workshop.addCar(new Saab95());

        System.out.println("Current number of cars: " + saab95Workshop.getNumberOfCars());
        Saab95 s = saab95Workshop.removeCar();
        System.out.println("Current number of cars after removal: " + saab95Workshop.getNumberOfCars());
    }
}