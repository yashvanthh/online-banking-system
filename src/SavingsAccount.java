public class SavingsAccount extends BankAccount {

    private double minBalance = 500;

    public SavingsAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {

        if (balance - amount < minBalance) {
            throw new InsufficientBalanceException("Minimum balance should be maintained.");
        }
        balance = balance - amount;
    }
}