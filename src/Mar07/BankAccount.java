package Mar07;

public class BankAccount {
    private String name;
    private double balance;

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public boolean withdraw(double amount) {
        System.out.println("WITHDRAWING");
        synchronized (this) {
            if (balance >= amount) {
                try {
                    Thread.sleep(3_000);
                } catch (InterruptedException e) {
                }
                balance -= amount;
                return true;
            }
            return false;
        }

    }

    public void deposit(double amount) {
        System.out.println("DEPOSIT");
        synchronized (this) {
            try {
                Thread.sleep(5_000);
            } catch (InterruptedException e) {
            }
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}
