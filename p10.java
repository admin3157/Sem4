import java.util.Scanner;

public class p10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("Select an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= 4) {
                    System.out.print("Enter first number: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input for number. Please try again.");
                        scanner.next(); // Consume invalid input
                        continue;
                    }
                    double num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input for number. Please try again.");
                        scanner.next(); // Consume invalid input
                        continue;
                    }
                    double num2 = scanner.nextDouble();
                    double result = 0;

                    try {
                        switch (choice) {
                            case 1:
                                result = add(num1, num2);
                                System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                                break;
                            case 2:
                                result = subtract(num1, num2);
                                System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                                break;
                            case 3:
                                result = multiply(num1, num2);
                                System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                                break;
                            case 4:
                                result = divide(num1, num2);
                                System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                                break;
                        }
                    } catch (ArithmeticException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } else if (choice == 5) {
                    exit = true;
                    System.out.println("Exiting calculator. Goodbye!");
                } else {
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer choice (1-5).");
                scanner.next(); // Consume invalid input
            }
            System.out.println();
        }
        scanner.close();
    }

    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return num1 / num2;
    }
}