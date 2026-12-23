public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Driver name cannot be empty.");
        }
        if (licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("License number cannot be empty.");
        }

        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver name: " + name);
        System.out.println("License number: " + licenseNumber);
    }
}