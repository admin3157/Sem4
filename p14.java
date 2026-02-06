class Student {
    String studentName;
    int rollNumber;

    static String studentDivision = "A";


    public void displayStudentDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
    }

   
    public static void displayStudentDivision() {
        System.out.println("Student Division: " + studentDivision);
    }

   
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.studentName = "Rohan";
        s1.rollNumber = 101;

        Student s2 = new Student();
        s2.studentName = "Rohit";
        s2.rollNumber = 102;

        s1.displayStudentDetails();
        Student.displayStudentDivision();

        System.out.println("---");

        s2.displayStudentDetails();
        
        Student.studentDivision = "B";
        Student.displayStudentDivision();
    }
}