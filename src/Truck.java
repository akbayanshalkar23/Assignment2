public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, Driver driver, double capacity, int numAxles) {
        super(brand, year, driver);

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        if (numAxles <= 0) {
            throw new IllegalArgumentException("Number of axles must be positive.");
        }

        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity);
        System.out.println("Number of axles: " + numAxles);
    }
}