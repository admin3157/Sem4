class BankAccount {

    
    int accountNumber;
    String accountHolderName;
    double balance;

   
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = bal;
    }

    
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited: " + amount);
        System.out.println("Total Balance: " + balance);
    }

   
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
            System.out.println("New Balance: " + balance);
        }
    }

  
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount(101, "Rahul", 20000);

        acc1.displayDetails();

        acc1.deposit(5000);
        acc1.withdraw(8000);
        acc1.withdraw(30000);
    }
}
