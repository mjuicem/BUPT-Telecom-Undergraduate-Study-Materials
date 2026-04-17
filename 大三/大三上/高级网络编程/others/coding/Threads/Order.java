package Threads;

/**
 * @author Junming Lin
 * @data 2024/10/18 12:53
 */
public class Order implements Runnable{
    public void run(){
        String threadName = Thread.currentThread().getName();
        System.out.println("I'm running in thread-"+threadName);
    }

    public static void main(String[] args) {
        Order order = new Order();
        for(int i = 0;i < 25;i ++){
            Thread thread = new Thread(order);
            thread.setName("Thread " + i);
            thread.start();
        }
    }
}
