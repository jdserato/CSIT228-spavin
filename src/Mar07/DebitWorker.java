package Mar07;

public class DebitWorker implements Runnable{
    private BankAccount account;
    private double amount;
    private String merchant;

    public DebitWorker(BankAccount account, double amount, String merchant) {
        this.account = account;
        this.amount = amount;
        this.merchant = merchant;
    }

    @Override
    public void run() {
        account.deposit(amount);
        System.out.println(merchant);
        System.out.println("ADDITIONAL: " + account.getBalance());
    }
}
