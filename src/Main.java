public class Main {
    public static void main(String[] args) {
        Driver sharedDriver = new Driver("Alex Morgan", "DRV-1001");
        Driver truckDriver = new Driver("Sam Taylor", "DRV-1002");

        Car car = new Car("Toyota", 2022, sharedDriver, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, sharedDriver, false);
        Truck truck = new Truck("Volvo", 2020, truckDriver, 12.5, 6);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            System.out.println("\n------------------------------");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println("Driver information:");
            vehicle.displayDriverInfo();
        }
    }
}