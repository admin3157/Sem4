class Employee {

   
    int id;
    String name;
    double salary;
    String department;

    Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    Employee(Employee e) {
        this.id = e.id;
        this.name = e.name;
        this.salary = e.salary;
        this.department = e.department;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Rahul", 50000, "IT");

        Employee emp2 = new Employee(emp1);

        emp2.department = "HR";

        System.out.println("Original Employee Details:");
        emp1.display();

        System.out.println("Copied Employee Details:");
        emp2.display();
    }
}
