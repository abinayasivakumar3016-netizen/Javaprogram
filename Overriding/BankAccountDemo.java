class BankAccount {

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws java.io.IOException {
        if (amount <= balance) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Insufficient Balance");
            return balance;
        }
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Minimum balance of 5000 must be maintained");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded");
            return balance;
        }
    }
}

public class BankAccountDemo {

    public static void main(String[] args) throws Exception {

        BankAccount account;

        SavingsAccount s = new SavingsAccount(101, 20000);
        CurrentAccount c = new CurrentAccount(102, 30000);
        SeniorCitizenAccount sc = new SeniorCitizenAccount(103, 10000);

        account = s;
        System.out.println("Savings Balance: " +
                account.withdraw(5000));

        account = c;
        System.out.println("Current Balance: " +
                account.withdraw(60000));

        account = sc;
        System.out.println("Senior Citizen Balance: " +
                account.withdraw(11000));
    }
}