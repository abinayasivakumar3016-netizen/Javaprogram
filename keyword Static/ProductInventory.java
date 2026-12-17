class Product {

    int productId;
    String name;
    double price;

    static double taxPercentage;

    // Static Block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Initialized!");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println();
    }

    // Constructor
    Product(int productId, String name, double price) {

        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Change Tax Percentage
    static void changeTax(double newTax) {

        taxPercentage = newTax;
    }

    // Calculate Final Price
    static double calculateFinalPrice(double price) {

        return price + (price * taxPercentage / 100);
    }

    // Display Product Details
    void display() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: Rs." + price);
        System.out.println("Tax: " + taxPercentage + "%");
        System.out.println("Final Price: Rs."
                + calculateFinalPrice(price));
        System.out.println();
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        // Creating product objects
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);

        System.out.println("Before Tax Revision\n");

        p1.display();
        p2.display();
        p3.display();

        // Changing tax percentage
        Product.changeTax(12.0);

        System.out.println("After Tax Revision\n");

        p1.display();
        p2.display();
        p3.display();

        // Calculate price without creating object
        System.out.println("Final price for Rs.10000: Rs."
                + Product.calculateFinalPrice(10000));
    }
}