package Mar07;

import java.util.List;

public class SalesWorker implements Runnable{
    List<String> breads;
    int id;
    static int ID = 1;

    public SalesWorker(List<String> breads) {
        this.breads = breads;
        id = ID++;
    }

    @Override
    public void run() {
        while (true) {
            if (breads.isEmpty()) {
                try {
                    synchronized (breads) {
                        breads.wait();
                    }
                } catch (InterruptedException e) {
                }
            } else {
                breads.removeFirst();
                System.out.println(id + " SOLD 1 bread. REMAINING: " + breads.size());
                try {
                    Thread.sleep(2_000);
                } catch (InterruptedException e) {

                }
            }
        }
    }
}
