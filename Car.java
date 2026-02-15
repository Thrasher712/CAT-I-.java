public class Car extends Vehicle {

    // Additional field
    private String fuelType;

    // Constructor
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // Calls Vehicle constructor
        this.fuelType = fuelType;
    }

    // Overridden method
    @Override
    public void displayDetails() {
        super.displayDetails(); // Display Vehicle details
        System.out.println("Fuel Type: " + fuelType);
    }
}
