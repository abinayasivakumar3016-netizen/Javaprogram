class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Display person details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    // Constructor
    Student(String name, int age, int rollNumber, String department) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.department = department;
    }

    // Display student details
    void display() {
        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    // Constructor
    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa,
                    String thesisTitle) {

        super(name, age, rollNumber, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    // Calculate result
    String calculateResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    // Display graduate student details
    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + calculateResult());
    }
}

public class StudentTest {
    public static void main(String[] args) {

        // Student 1
        GraduateStudent s1 = new GraduateStudent(
            "Abinaya", 20, 101,
            "Information Technology", 9.2,
            "Machine Learning"
        );

        // Student 2
        GraduateStudent s2 = new GraduateStudent(
            "Priya", 21, 102,
            "Computer Science", 7.8,
            "Cloud Computing"
        );

        // Student 3
        GraduateStudent s3 = new GraduateStudent(
            "Kavya", 22, 103,
            "Electronics", 6.5,
            "Artificial Intelligence"
        );

        System.out.println("Student 1 Details");
        s1.display();

        System.out.println("\nStudent 2 Details");
        s2.display();

        System.out.println("\nStudent 3 Details");
        s3.display();
    }
}