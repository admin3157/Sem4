class Employee {

   
    static String companyName = "Tech Solutions Pvt Ltd";

    
    int empId;
    String empName;
    String empDesignation;
    double empSalary;

    
    Employee(int id, String name, String designation, double salary) {
        empId = id;
        empName = name;
        empDesignation = designation;
        empSalary = salary;
    }

   
    void displayEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Designation: " + empDesignation);
        System.out.println("Employee Salary: " + empSalary);
        System.out.println("-----------------------------------");
    }

    
    static void displayCompanyDetails() {
        System.out.println("Company Name: " + companyName);
        System.out.println("===================================");
    }

    public static void main(String[] args) {

        Employee.displayCompanyDetails();

       
        Employee e1 = new Employee(101, "Rahul", "Manager", 50000);
        Employee e2 = new Employee(102, "Sneha", "Developer", 40000);
        Employee e3 = new Employee(103, "Amit", "Tester", 35000);
        Employee e4 = new Employee(104, "Priya", "HR", 30000);
        Employee e5 = new Employee(105, "Karan", "Support", 28000);

      
        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();
        e4.displayEmployeeDetails();
        e5.displayEmployeeDetails();
    }
}
