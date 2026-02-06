import java.util.Scanner;

class p6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Length :");
        float len = input.nextFloat();
        System.out.print("Enter The Breadth :");
        float bre = input.nextFloat();
        float area = len * bre;
        float perimeter = 2 * (len + bre);
        System.out.println("Area of Rectangle : " + area);
        System.out.println("Perimeter of Rectangle : " + perimeter);
        input.close(); // Close the scanner
    }
}