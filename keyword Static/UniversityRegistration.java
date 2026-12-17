class Student {

    int studentId;
    String name;

    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;

        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    static void displayTotalStudents() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class UniversityRegistration {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Abinaya");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Arun");
        Student s4 = new Student(104, "Kavi");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayTotalStudents();
    }
}