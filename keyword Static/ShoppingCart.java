class Customer {

    String customerName;
    int cartCount;

    static int totalProducts = 0;

    Customer(String customerName) {
        this.customerName = customerName;
        this.cartCount = 0;
    }

    void addProducts(int count) {

        cartCount += count;
        totalProducts += count;

        System.out.println(count + " products added to " + customerName + "'s cart.");
    }

    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartCount);
        System.out.println();
    }

    static void displayTotalProducts() {

        System.out.println("Total Products Added: " + totalProducts);
    }
}

public class ShoppingCart {

    public static void main(String[] args) {

        Customer c1 = new Customer("Abinaya");
        Customer c2 = new Customer("Priya");
        Customer c3 = new Customer("Arun");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        System.out.println("\nIndividual Cart Details\n");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        Customer.displayTotalProducts();
    }
}