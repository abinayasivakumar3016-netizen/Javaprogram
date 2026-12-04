Class Student {


    private int id = 101;
    String name = "Sasmitha";  
    public int age = 20;

    
    private void displayId() {
        System.out.println("Student ID: " + id);
    }

    void displayName() {  
        System.out.println("Student Name: " + name);
    }

    public void displayAge() {
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.displayId();
        s.displayName();
        s.displayAge();
    }
}