    
// Base Vehicle Class
class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected double rentPerDay;
    
    // Constructor
    public Vehicle(String vehicleNumber, String brand, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }
    
    // Method to calculate rent
    public double calculateRent(int days) {
        return rentPerDay * days;
    }
    
    // Method to display vehicle details
    public void displayDetails(int days) {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: Rs." + rentPerDay);
        System.out.println("Rent for " + days + " days: Rs." + calculateRent(days));
    }
}

// Car Subclass
class Car extends Vehicle {
    private String fuelType;
    private int seatingCapacity;
    
    // Constructor
    public Car(String vehicleNumber, String brand, double rentPerDay, 
               String fuelType, int seatingCapacity) {
        super(vehicleNumber, brand, rentPerDay);
        this.fuelType = fuelType;
        this.seatingCapacity = seatingCapacity;
    }
    
    // Override calculateRent method - Cars have higher rate + additional features
    @Override
    public double calculateRent(int days) {
        // Cars have 20% higher rate
        double baseRent = super.calculateRent(days);
        return baseRent + (baseRent * 0.2);
    }
    
    // Override display method to show car-specific details
    @Override
    public void displayDetails(int days) {
        System.out.println("\n--- CAR DETAILS ---");
        super.displayDetails(days);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("--------------------------------");
    }
}

// Bike Subclass
class Bike extends Vehicle {
    private String bikeType;
    private boolean hasCarrier;
    
    // Constructor
    public Bike(String vehicleNumber, String brand, double rentPerDay,
                String bikeType, boolean hasCarrier) {
        super(vehicleNumber, brand, rentPerDay);
        this.bikeType = bikeType;
        this.hasCarrier = hasCarrier;
    }
    
    // Override calculateRent method - Bikes have lower rate
    @Override
    public double calculateRent(int days) {
        // Bikes have 10% discount
        double baseRent = super.calculateRent(days);
        return baseRent - (baseRent * 0.1);
    }
    
    // Override display method to show bike-specific details
    @Override
    public void displayDetails(int days) {
        System.out.println("\n--- BIKE DETAILS ---");
        super.displayDetails(days);
        System.out.println("Bike Type: " + bikeType);
        System.out.println("Has Carrier: " + (hasCarrier ? "Yes" : "No"));
        System.out.println("--------------------------------");
    }
}

// Main Class to test the system
public class VehicleRentalSystem {
    public static void main(String[] args) {
        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");
        
        // Creating vehicle objects (Polymorphism demonstration)
        Vehicle v1 = new Car("KA01AB1234", "Toyota", 1000, "Petrol", 5);
        Vehicle v2 = new Bike("KA02CD5678", "Honda", 300, "Sports", true);
        Vehicle v3 = new Car("KA03EF9012", "Hyundai", 1200, "Diesel", 7);
        Vehicle v4 = new Bike("KA04GH3456", "Hero", 200, "Commuter", false);
        
        // Rental duration
        int rentalDays = 3;
        
        System.out.println("Rental Duration: " + rentalDays + " days\n");
        
        // Display all vehicle details and rental calculations
        v1.displayDetails(rentalDays);
        v2.displayDetails(rentalDays);
        v3.displayDetails(rentalDays);
        v4.displayDetails(rentalDays);
        
        // Additional demonstration: Array of vehicles (polymorphism)
        System.out.println("\n=== POLYMORPHISM DEMONSTRATION ===");
        System.out.println("Processing all vehicles in a loop:\n");
        
        Vehicle[] vehicles = {v1, v2, v3, v4};
        int[] daysArray = {3, 5, 2, 4};
        
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("Vehicle " + (i+1) + " (" + 
                (vehicles[i] instanceof Car ? "Car" : "Bike") + 
                ") rent for " + daysArray[i] + " days: Rs." + 
                vehicles[i].calculateRent(daysArray[i]));
        }
        
        // Sample output matching the requirement
        System.out.println("\n=== SAMPLE OUTPUT (As per requirement) ===");
        Car sampleCar = new Car("SAMPLE01", "Sample Car", 1000, "Petrol", 5);
        Bike sampleBike = new Bike("SAMPLE02", "Sample Bike", 300, "Standard", false);
        System.out.println("Car Rent for 3 days: Rs." + sampleCar.calculateRent(3));
        System.out.println("Bike Rent for 3 days: Rs." + sampleBike.calculateRent(3));
    }
}
