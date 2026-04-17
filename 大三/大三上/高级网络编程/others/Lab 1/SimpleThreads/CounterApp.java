package SimpleThreads;

public class CounterApp {
    public static void main(String[] args) {
        Counter counterThread = new Counter();
        Thread sleepyCounterThread = new Thread(new SleepyCounter());

        counterThread.start();
        sleepyCounterThread.start();
    }
}
