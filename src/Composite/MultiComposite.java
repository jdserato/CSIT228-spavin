package Composite;

public class MultiComposite {
    static ThreadSafeCounter count = new ThreadSafeCounter();
    public static void main(String[] args) {
        int n = 500_000;
        int thr = 100;
        int div = n / thr;
        CompositeWorker[] workers = new CompositeWorker[thr];
        for (int i = 0; i < thr; i++) {
            workers[i] = new CompositeWorker(div*i+1, i==thr-1?n:div*(i+1));
        }
        long begin = System.currentTimeMillis();
        Thread[] threads = new Thread[thr];
        for (int i = 0; i < thr; i++) {
            threads[i] = new Thread(workers[i]);
//            System.out.println("AFTER NEW THREAD " + threads[i].getState());
//            System.out.println("AFTER NEW THREAD " + threads[i].isAlive());
            threads[i].start();
//            System.out.println("AFTER START " + threads[i].getState());
//            System.out.println("AFTER START " + threads[i].isAlive());
        }
//        while (true) {
//            System.out.println(threads[0].getState());
//            threads[0].interrupt();
//        }
        for (int i = 0; i < thr; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("TIME = " + (end-begin));
        System.out.println("COUNT = " + count.getValue());
    }
}
