package Composite;

public class ThreadSafeCounter {
    private int count;

    synchronized public void increment() {
        count++;
    }

    synchronized public int getValue() {
        return count;
    }
}
