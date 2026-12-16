class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle Default Constructor Called");
        registrationNumber = "Not Assigned";
        brand = "Not Assigned";
        rentPerDay = 0.0;
    }

    // Parameterized constructor
    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle Parameterized Constructor Called");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor Called");
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car Default Constructor Called");
        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);

        System.out.println("Car Parameterized Constructor Called");

        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c);

        System.out.println("Car Copy Constructor Called");

        this.seats = c.seats;
        this.ac = c.ac;
    }

    // Calculate rent
    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void displayCar() {
        display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class CarTest {
    public static void main(String[] args) {

        // Fully specified car
        System.out.println("\n1. Fully Specified Car");

        Car c1 = new Car("TN38AB1234", "Toyota",
                         2000, 5, true);

        c1.displayCar();

        System.out.println("Rent for 3 days: " +
                           c1.calculateRent(3));


        // Placeholder car
        System.out.println("\n2. Placeholder Car");

        Car c2 = new Car();

        c2.displayCar();


        // Clone of existing car
        System.out.println("\n3. Cloned Car");

        Car c3 = new Car(c1);

        c3.displayCar();

        System.out.println("Rent for 2 days: " +
                           c3.calculateRent(2));
    }
}