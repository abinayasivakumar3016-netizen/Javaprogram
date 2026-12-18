class Vehicle {

    protected void startEngine() {
        System.out.println("Starting Vehicle Engine");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Service Completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Ignition Started");
    }

    @Override
    public double calculateMileage() {
        return 20.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car - Mileage: " +
                           calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car - Mileage: " +
                           calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric Power Activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car - Combined Mileage: " +
                           calculateMileage());
    }
}

public class VehicleDemo {

    public static void main(String[] args) {

        Vehicle v;

        PetrolCar p = new PetrolCar();
        ElectricCar e = new ElectricCar();
        HybridCar h = new HybridCar();

        System.out.println("PETROL CAR");
        v = p;
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        System.out.println("\nELECTRIC CAR");
        v = e;
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        System.out.println("\nHYBRID CAR");
        v = h;
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        System.out.println("\nSERVICE DETAILS");
        v.serviceVehicle();
    }
}
