package InterruptsAndThreadCoordination;
import SimpleThreads.Counter;
// import SimpleThreads.SleepyCounter;

public class CounterApp {
    public static void main(String[] args) {
        Counter counterThread = new Counter();
        Thread sleepyCounterThread = new Thread(new SleepyCounter());

        counterThread.start();
        sleepyCounterThread.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // sleepyCounterThread.interrupt(); 
        pleaseFinish(sleepyCounterThread);
        pleaseFinish(counterThread);
        try {
            sleepyCounterThread.join();
            counterThread.join(); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Finished");
    }

    public static void pleaseFinish(Thread thread) {
        thread.interrupt(); 
    }
}
