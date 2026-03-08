package Mar07;

public class CostWorker implements Runnable{
    private BankAccount account;
    private double amount;
    private String merchant;

    public CostWorker(BankAccount account, double amount, String merchant) {
        this.account = account;
        this.amount = amount;
        this.merchant = merchant;
    }

    @Override
    public void run() {
        System.out.println(merchant + ": " + account.withdraw(amount));
        System.out.println("REMAINING: " + account.getBalance());
    }
}
