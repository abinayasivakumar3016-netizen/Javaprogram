class Institution {
    String name;
    String location;

    // Constructor
    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution Object Created");
    }

    void display() {
        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    // Cleanup method
    void cleanup() {
        System.out.println("Institution Object Destroyed");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    // Constructor
    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College Object Created");
    }

    void display() {
        super.display();

        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + numberOfDepartments);
    }

    // Cleanup method
    void cleanup() {
        System.out.println("College Object Destroyed");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    // Constructor
    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Object Created");
    }

    void display() {
        super.display();

        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    // Cleanup method
    void cleanup() {
        System.out.println("Department Object Destroyed");
        super.cleanup();
    }
}

public class UniversityTest {
    public static void main(String[] args) {

        System.out.println("Creating Department Object");

        Department d1 = new Department(
            "Hindusthan College",
            "Coimbatore",
            "Anna University",
            8,
            "Information Technology",
            "Dr. Kumar"
        );

        System.out.println("\nDepartment Details");
        d1.display();

        System.out.println("\nCleaning Up Objects");

        d1.cleanup();

        d1 = null;
    }
}