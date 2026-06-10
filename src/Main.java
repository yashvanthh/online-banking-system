import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            List<BankAccount> accounts = new ArrayList<>();

            accounts.add(new SavingsAccount(101, "Rahul", 15000));
            accounts.add(new CurrentAccount(102, "Sneha", 8000));
            accounts.add(new SavingsAccount(103, "Arjun", 20000));
            accounts.add(new CurrentAccount(104, "Priya", 12000));
            new BankAccount();


            accounts.get(0).withdraw(2000);

            accounts.stream()
                    .filter(a -> a.getBalance() > 10000)
                    .forEach(a -> System.out.println(a.getBalance()));


            accounts.stream()
                    .map(a -> a.getBalance())
                    .forEach(System.out::println);

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

    }
}