
 class BankAccount {
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient balance");
    }

    public void display() {
        System.out.println("Name: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}
 // Main class
public class BankingSystem {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Sandesh", 5000);
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.display();
    }
}
