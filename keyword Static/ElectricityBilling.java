class Consumer {

    int consumerNumber;
    int units;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, int units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void changeRate(double newRate) {
        pricePerUnit = newRate;
    }

    static double calculateBill(int units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);
        System.out.println("Bill Amount: Rs." + calculateBill(units));
        System.out.println();
    }
}

public class ElectricityBilling {

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Before Rate Revision");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Changing electricity rate
        Consumer.changeRate(7.00);

        System.out.println("After Rate Revision");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Calculate bill without creating an object
        System.out.println("Bill for 250 units: Rs."
                + Consumer.calculateBill(250));
    }
}