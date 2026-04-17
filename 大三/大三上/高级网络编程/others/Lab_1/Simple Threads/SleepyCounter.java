public class SleepyCounter implements Runnable {
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            for (int i = 10; i <= 500; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(50); // Sleep for 0.05 seconds
                } catch (InterruptedException e) {
                    System.out.println("Thread was interrupted: " + e.getMessage());
                    Thread.currentThread().interrupt(); // Preserve interrupt status
                    break; // Exit the loop
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread thread = new Thread(new SleepyCounter());
        thread.start();
    }
}