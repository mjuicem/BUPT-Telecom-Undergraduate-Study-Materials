package SimpleThreads;
public class SleepyCounter implements Runnable {
    
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            for (int i = 10; i <= 500; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    System.out.println("Thread was interrupted: " + e.getMessage());
                    Thread.currentThread().interrupt(); 
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        Thread sleepyCounterThread = new Thread(new SleepyCounter());
        sleepyCounterThread.start();
    }
}