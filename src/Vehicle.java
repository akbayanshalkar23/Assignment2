import java.util.Objects;

public abstract class Vehicle {
    protected String brand;
    private int year;
    private Driver driver;

    public Vehicle(String brand, int year, Driver driver) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive.");
        }

        this.brand = brand;
        this.year = year;
        this.driver = Objects.requireNonNull(driver, "Driver cannot be null.");
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + getYear());
    }

    int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = Objects.requireNonNull(driver, "Driver cannot be null.");
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("No driver assigned.");
        } else {
            driver.displayDriverInfo();
        }
    }
}