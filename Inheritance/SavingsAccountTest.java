class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount account) {
        this.accountNumber = account.accountNumber;
        this.holderName = account.holderName;
        this.balance = account.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdraw method
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Withdrawal Rejected!");
            System.out.println("Minimum balance must be maintained.");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;

        System.out.println("Interest Added: " + interest);
    }

    // Display savings account details
    void displaySavings() {
        display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class SavingsAccountTest {
    public static void main(String[] args) {

        // Existing bank account
        BankAccount account =
                new BankAccount(101, "Abinaya", 10000);

        // Create savings account as a duplicate
        SavingsAccount savings =
                new SavingsAccount(account, 5, 2000);

        System.out.println("Savings Account Details");
        savings.displaySavings();

        // Successful withdrawal
        System.out.println("\nFirst Withdrawal: 3000");
        savings.withdraw(3000);

        System.out.println("Current Balance: " + savings.balance);

        // Rejected withdrawal
        System.out.println("\nSecond Withdrawal: 6000");
        savings.withdraw(6000);

        System.out.println("Current Balance: " + savings.balance);

        // Add interest
        System.out.println("\nCredit Interest");
        savings.creditInterest();

        System.out.println("Final Balance: " + savings.balance);
    }
}