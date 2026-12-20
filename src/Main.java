public class Main {

    public static void main(String[] args) {
        Driver driver1 = new Driver("Aidar", "KZ123456");
        Driver driver2 = new Driver("Dana", "KZ654321");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            if (vehicle.getDriver() != null) {
                vehicle.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
            System.out.println("------------------------");
        }
    }
}