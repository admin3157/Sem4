import java.util.Scanner;

public class p7 {
    public static void main(String[] args) {
        int number;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        number = scanner.nextInt();

        // Check if the number is a multiple of 5 using the modulo operator
        if (number % 5 == 0) {
            System.out.println(number + " is a multiple of 5.");
        } else {
            System.out.println(number + " is not a multiple of 5.");
        }

        scanner.close();
    }
}