class Employee {

    String emp_name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.emp_name = name;
        this.age = age;
        this.salary = salary;
    }

    void displayInformation() {
        System.out.println("Employee Name: " + emp_name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    void calculateTax() {
        double tax;

        if (salary <= 20000) {
            tax = salary * 0.001;   // 0.1%
        } 
        else if (salary <= 50000) {
            tax = salary * 0.002;   // 0.2%
        } 
        else {
            tax = salary * 0.003;   // 0.3%
        }

        System.out.println("Tax Amount: " + tax);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Rahul", 25, 18000);
        Employee e2 = new Employee("Sneha", 30, 45000);
        Employee e3 = new Employee("Amit", 35, 70000);

        e1.displayInformation();
        e1.calculateTax();

        e2.displayInformation();
        e2.calculateTax();

        e3.displayInformation();
        e3.calculateTax();
    }
}
