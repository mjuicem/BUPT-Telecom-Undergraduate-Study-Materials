import java.io.*;

class MyThread extends Thread {
    volatile  Object obj22;
     public void run(){ 
         try { 
             Thread.sleep(1000); 
             obj22=new Object();
             System.out.println("Finished!");
             } catch(InterruptedException e){
                   System.out.println("I’m interrupted!");
                    System.exit(-1); 
            } 
    }
}


public class Sync {
    public static void main(String argv[]) {
        MyThread t1 = new MyThread();
         t1.start(); 
         try {
              t1.interrupt(); 
        } catch(Exception e) { 
            System.out.println("Exception handled "+e);
    } 
}
}