class BankAccount {
    private double balance;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        b.setBalance(10000);

        System.out.println("Balance: " + b.getBalance());
    }
}
