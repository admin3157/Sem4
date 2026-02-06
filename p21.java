class StudentGradeCons {

   
    int studentId;
    String studentName;
    double mark1, mark2, mark3;
    double average;

    
    StudentGradeCons(int id, String name, double m1, double m2, double m3) {
        studentId = id;
        studentName = name;
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }

    
    void calculateAverage() {
        average = (mark1 + mark2 + mark3) / 3;
    }

   
    String getGrade() {
        if (average >= 90)
            return "A";
        else if (average >= 75)
            return "B";
        else if (average >= 60)
            return "C";
        else if (average >= 50)
            return "D";
        else
            return "Fail";
    }

   
    void display() {
        calculateAverage();   
        
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + getGrade());   
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {

       
        StudentGradeCons s1 = new StudentGradeCons(101, "Rahul", 85, 78, 90);
        StudentGradeCons s2 = new StudentGradeCons(102, "Sneha", 65, 70, 60);
        StudentGradeCons s3 = new StudentGradeCons(103, "Amit", 45, 50, 40);

       
        s1.display();
        s2.display();
        s3.display();
    }
}
