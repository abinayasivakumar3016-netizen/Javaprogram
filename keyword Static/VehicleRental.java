class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    void display() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {

        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static void displayTotalVehicles() {

        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Car");
        Vehicle v4 = new Vehicle("TN38GH3456", "Bus");

        System.out.println("Vehicle Details\n");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        // Display total vehicle count
        Vehicle.displayTotalVehicles();

        // Compare vehicle categories
        System.out.println("\nCategory Comparison");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + Vehicle.compareCategory(v1, v3));
    }
}