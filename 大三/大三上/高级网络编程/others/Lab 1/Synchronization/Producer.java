package Synchronization;

public class Producer implements Runnable{
    private Buffer bf;
    public Producer(Buffer bf){
        this.bf = bf;
    }

    public void run(){
        for(int i = 0; i <= 50;i ++){
            bf.put(i);
        }
    }
}

