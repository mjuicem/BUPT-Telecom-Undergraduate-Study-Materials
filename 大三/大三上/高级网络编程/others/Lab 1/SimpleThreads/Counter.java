package SimpleThreads;
public class Counter extends Thread {
    public void run() {
        while(!Thread.currentThread().isInterrupted()) {
            for (int i = 10; i <= 500; i++) {
                System.out.println(i);
            }
        }
    }
}