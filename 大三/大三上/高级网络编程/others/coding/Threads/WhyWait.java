package Threads;


/**
 * @author Junming Lin
 * @data 2024/10/17 21:13
 */
public class WhyWait extends Thread{
    public static int sum;
    public void run(){
        synchronized (this){
            for(int i = 1;i <= 10; i++){
                sum = sum + 1;
            }
            notify();
        }
    }

    public static void main(String[] args) throws Exception{
        WhyWait ww = new WhyWait();
        ww.start();
        synchronized (ww){
            try{
                ww.wait(100);
            }catch (InterruptedException ie){
                ie.printStackTrace();
                System.exit(1);
            }
            System.out.println("sum = "+ ww.sum);
        }
    }
}
