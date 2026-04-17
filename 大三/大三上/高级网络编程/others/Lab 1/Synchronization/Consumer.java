package Synchronization;

public class Consumer implements Runnable{
    private Buffer bf;
    public Consumer(Buffer bf){
        this.bf = bf;
    }

    public void run(){
        for(int i = 0; i <= 50;i ++){
            System.out.println(bf.get());
        }
    }
}
