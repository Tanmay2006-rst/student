class javapipeline {

    int studentId;
    String name;
    String department;
    double marks;

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.studentId = 101;
        s1.name = "Rahul";
        s1.department = "Computer Science";
        s1.marks = 89.5;

        System.out.println("Student Details");
        System.out.println("----------------");

        s1.displayDetails();
    }
}
