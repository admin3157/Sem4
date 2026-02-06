import java.util.Scanner;

public class p5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalSubjects = 5;
        double totalMarks = 0;

        System.out.println("Enter marks for " + totalSubjects + " subjects (out of 100):");

        for (int i = 0; i < totalSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            totalMarks += scanner.nextInt();
        }

        double percentage = (totalMarks / (totalSubjects * 100)) * 100;

        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.print("Division: ");

        if (percentage >= 60) {
            System.out.println("First Division");
        } else if (percentage >= 50) {
            System.out.println("Second Division");
        } else if (percentage >= 40) {
            System.out.println("Third Division");
        } else {
            System.out.println("Fail");
        }

        scanner.close();
    }
}