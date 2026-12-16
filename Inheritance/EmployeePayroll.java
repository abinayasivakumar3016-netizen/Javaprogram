class Employee {
    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    // Parameterized constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    // Calculate total salary
    double calculateSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }

    // Display employee details
    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("--------------------------");
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        // Manager registered with full details
        Manager m1 = new Manager(101, "Arun", 50000, 10, 5);

        // Manager registered without details
        Manager m2 = new Manager();

        System.out.println("Manager with Full Details:");
        m1.displayDetails();

        System.out.println("Manager without Details:");
        m2.displayDetails();
    }
}