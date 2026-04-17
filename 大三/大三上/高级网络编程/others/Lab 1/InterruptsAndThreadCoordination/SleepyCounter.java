package InterruptsAndThreadCoordination;

public class SleepyCounter implements Runnable {
    
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            for (int i = 10; i <= 500; i++) {
                System.out.println(i);
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Thread was interrupted.");
                    return; 
                }
            }
        }
    }
    public static void main(String[] args) {
        Thread sleepyCounterThread = new Thread(new SleepyCounter());
        sleepyCounterThread.start();
    }
}