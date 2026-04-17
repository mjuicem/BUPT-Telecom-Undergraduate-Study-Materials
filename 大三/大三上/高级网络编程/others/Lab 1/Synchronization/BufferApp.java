package Synchronization;

public class BufferApp {
    public static void main(String[] args) {
        Buffer bf = new Buffer(50);
        Thread producer = new Thread(new Producer(bf));
        Thread consumer = new Thread(new Consumer(bf));
        producer.start();
        consumer.start();
    }
}
