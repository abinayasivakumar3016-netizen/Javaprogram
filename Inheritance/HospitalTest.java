import java.util.ArrayList;

class Staff {
    int id;
    String name;
    double salary;

    // Constructor
    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Calculate salary
    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}

// Doctor class
class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    // Doctor salary = Basic salary + consultation fees
    double calculatePay() {
        return salary + (consultationFee * patientsSeen);
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Patients Seen: " + patientsSeen);
        System.out.println("Total Salary: " + calculatePay());
    }
}

// Nurse class
class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    // Nurse gets night shift allowance
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        } else {
            return salary;
        }
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Total Salary: " + calculatePay());
    }
}

// Technician class
class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    // Technician gets certification bonus
    double calculatePay() {
        return salary + (certifications * 1000);
    }

    void display() {
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("Total Salary: " + calculatePay());
    }
}

// Main class
public class HospitalTest {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        // Create Doctor
        staffList.add(new Doctor(
            101, "Arun", 50000,
            "Cardiology", 500, 20
        ));

        // Create Nurse
        staffList.add(new Nurse(
            102, "Priya", 25000,
            "Night", 5
        ));

        // Create Technician
        staffList.add(new Technician(
            103, "Kumar", 30000,
            "Blood Lab", 3
        ));

        System.out.println("HOSPITAL PAYROLL REPORT");
        System.out.println("------------------------");

        double totalPayroll = 0;

        // Display mixed staff payroll
        for (Staff s : staffList) {

            s.display();

            System.out.println("------------------------");

            totalPayroll += s.calculatePay();
        }

        System.out.println("Total Hospital Payroll: " + totalPayroll);
    }
}