import java.util.Scanner;

public class p8 {
    public static void main(String[] args) {
        int number, digit, sum = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input an integer: ");
        number = scanner.nextInt();
        scanner.close();

        int temp = number; 

        while(temp > 0) {
            digit = temp % 10;           
            sum = sum + digit;          
            temp = temp / 10;
        }

        System.out.println("The sum of digits of " + number + " is: " + sum);
    }
}