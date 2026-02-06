public class Student {
private int enrollmentNo;
private String name;
private char gender;
public Student(int enrollmentNo, String name, char gender) {
this.enrollmentNo = enrollmentNo;
this.name = name;
this.gender = gender;
}
public int getEnrollmentNo() {
return enrollmentNo;
}
public String getName() {
return name;
}
public char getGender() {
return gender;
}
public void displayDetails() {
System.out.println("Enrollment No: " + enrollmentNo);
System.out.println("Name: " + name);
System.out.println("Gender: " + gender);
}
public static void main(String[] args) {
Student student1 = new Student(101, "Rohan", 'M');
student1.displayDetails();
}
}