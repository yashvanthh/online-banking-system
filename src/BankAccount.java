public class BankAccount {

    protected int accountNumber;
    protected String name;
    protected double balance;

    public BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.balance = balance;
        new BankAccount();
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        balance = balance - amount;
    }

    public double getBalance() {
        return balance;
    }
}