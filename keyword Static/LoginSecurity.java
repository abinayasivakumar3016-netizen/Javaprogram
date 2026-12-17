class User {

    String username;
    String password;

    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    // Static Block
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Initialized!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    // Constructor
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Login Method
    void login(String enteredPassword) {

        if (!checkEligibility(this)) {
            System.out.println(username + " account is locked!");
            return;
        }

        if (password.equals(enteredPassword)) {

            System.out.println(username + " Login Successful!");

            attempts = 0;

        } else {

            attempts++;

            System.out.println(username + " Incorrect Password!");
            System.out.println("Attempts: " + attempts);

            if (attempts >= maxAttempts) {

                locked = true;

                System.out.println(username + " Account Locked!");
            }
        }

        System.out.println();
    }

    // Static Method
    static boolean checkEligibility(User user) {

        return !user.locked && user.attempts < maxAttempts;
    }

    // Display User Details
    void display() {

        System.out.println("Username: " + username);
        System.out.println("Login Attempts: " + attempts);
        System.out.println("Account Locked: " + locked);
        System.out.println();
    }
}

public class LoginSecurity {

    public static void main(String[] args) {

        // Creating three users
        User u1 = new User("Abinaya", "abc123");
        User u2 = new User("Priya", "pass123");
        User u3 = new User("Arun", "java123");

        // Successful Login
        System.out.println("User 1 Login:");
        u1.login("abc123");

        // Incorrect Password
        System.out.println("User 2 Login:");
        u2.login("wrong");
        u2.login("wrong");

        // Account Locking
        System.out.println("User 3 Login:");
        u3.login("wrong");
        u3.login("wrong");
        u3.login("wrong");

        // Checking Locked Account
        u3.login("java123");

        // Display User Details
        System.out.println("Final User Details:");

        u1.display();
        u2.display();
        u3.display();

    }
}