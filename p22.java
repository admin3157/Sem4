class Shape {

    double area;

    Shape(double radius) {
        area = 3.14 * radius * radius;
        System.out.println("Shape: Circle");
    }

    Shape(double length, double width) {
        area = length * width;
        System.out.println("Shape: Rectangle");
    }

    Shape(double base, double height, int dummyValue) {
        area = 0.5 * base * height;
        System.out.println("Shape: Triangle");
    }

    void displayArea() {
        System.out.println("Area: " + area);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Shape circle = new Shape(5);
        circle.displayArea();

        Shape rectangle = new Shape(4, 6);
        rectangle.displayArea();

        Shape triangle = new Shape(8, 5, 1);
        triangle.displayArea();
    }
}
