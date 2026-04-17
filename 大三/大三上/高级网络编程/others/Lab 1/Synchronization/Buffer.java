package Synchronization;

public class Buffer {
    private int[] buf;
    private int last;

    public Buffer(int size){
        buf = new int[size];
        last = 0;
    }

    public boolean isFull(){
        return (last == buf.length);
    }
    public boolean isEmpty(){
        return (last == 0);
    }

    public synchronized int get(){
        while(isEmpty()){
            try{
                wait();
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        int val = buf[0];
        System.arraycopy(buf, 1, buf, 0, --last);
        notify();
        return val;
    }
    public synchronized void put(int val){
        while(isFull()){
            try{
                wait();
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        buf[last++] = val;
        notify();
    }
}