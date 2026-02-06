import java.util.Scanner;

public class p9 {
    public static void main(String[] args) {
        int num, reversedNum = 0, remainder;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an integer: ");
        num = scanner.nextInt();

        while (num != 0) {
            remainder = num % 10;
            reversedNum = reversedNum * 10 + remainder;
            num /= 10;
        }

        System.out.println("Reversed Number: " + reversedNum);
        scanner.close();
    }
}