class Bank {

    double balance = 0;

    void deposit(int amount) {
        balance += amount;
        System.out.println("Cash Deposit of Rs. " + amount + " successful.");
        System.out.println("Total Balance: " + balance);
        System.out.println("---------------------------");
    }

    void deposit(int amount, String chequeNo) {
        balance += amount;
        System.out.println("Cheque Deposit of Rs. " + amount + " successful.");
        System.out.println("Cheque Number: " + chequeNo);
        System.out.println("Total Balance: " + balance);
        System.out.println("---------------------------");
    }

    void deposit(double amount, String transactionId) {
        balance += amount;
        System.out.println("Online Transfer of Rs. " + amount + " successful.");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Total Balance: " + balance);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        Bank b = new Bank();

        b.deposit(5000);                      
        b.deposit(10000, "CHQ12345");         
        b.deposit(7500.50, "TXN98765");       
    }
}
