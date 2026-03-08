package Mar07;

import java.util.List;

public class BakerWorker implements Runnable{
    List<String> breads;

    public BakerWorker(List<String> breads) {
        this.breads = breads;
    }

    @Override
    public void run() {
        while (true) {
            breads.add("Spanish");
            breads.add("Croissant");
            System.out.println("Baked 2 breads. TOTAL " + breads.size());
            synchronized (breads) {
                breads.notifyAll();
            }
            try {
                Thread.sleep((long) (Math.random()*10_000));
            } catch (InterruptedException e) {

            }
        }
    }
}
