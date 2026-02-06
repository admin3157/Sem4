import java.util.Scanner;

class BankManagement {

    int accountNumber;
    String holderName;
    double balance;

    void createAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
        System.out.println("Account Created Successfully!");
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        }
    }

    void checkBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankManagement bm = new BankManagement();

        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    bm.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Enter Amount to Deposit: ");
                    double dep = sc.nextDouble();
                    bm.deposit(dep);
                    break;

                case 3:
                    System.out.print("Enter Amount to Withdraw: ");
                    double wd = sc.nextDouble();
                    bm.withdraw(wd);
                    break;

                case 4:
                    bm.checkBalance();
                    break;

                case 5:
                    System.out.println("Thank You for Using Bank System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
