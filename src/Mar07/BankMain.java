package Mar07;

import java.util.ArrayList;
import java.util.List;

public class BankMain {
    public static void main(String[] args) {
        BankAccount vince = new BankAccount("Vince", 1000);
        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(new CostWorker(vince, 300, "MCWD")));
        threads.add(new Thread(new CostWorker(vince, 280, "Genshin")));
        threads.add(new Thread(new CostWorker(vince, 600, "VECO")));
        threads.add(new Thread(new DebitWorker(vince, 500, "salary")));
        for (Thread t : threads) {
            t.start();
        }
//        while (true) {
//            for (Thread t : threads) {
//                System.out.println(t.getState());
//            }
//        }
//        System.out.println(vince.getBalance());
    }
}
