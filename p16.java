class BankAccount {

    
    String accountHolderName;
    double balance;

    
    BankAccount() {
        accountHolderName = "Not Provided";
        balance = 0.0;
    }

    
    void displayDetails() {
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

       
        BankAccount acc1 = new BankAccount();

        
        acc1.accountHolderName = "Rahul";
        acc1.balance = 25000;

       
        acc1.displayDetails();
    }
}
