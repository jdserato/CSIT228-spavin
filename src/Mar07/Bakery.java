package Mar07;

import java.util.ArrayList;
import java.util.List;

public class Bakery {
    public static void main(String[] args) {
        List<String> breads = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(new BakerWorker(breads)));
        threads.add(new Thread(new SalesWorker(breads)));
        threads.add(new Thread(new SalesWorker(breads)));
        threads.add(new Thread(new SalesWorker(breads)));
        for (Thread t : threads) {
            t.start();
        }
    }
}
