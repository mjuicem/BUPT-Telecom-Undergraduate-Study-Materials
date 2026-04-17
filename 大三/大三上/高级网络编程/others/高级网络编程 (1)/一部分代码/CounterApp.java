class Counter extends Thread {
	private int cnt;
	private void ins() {
		cnt=cnt+1;
		System.out.println(this.getName()+": "+cnt);
	}
	Counter() {
		cnt=10;
	}
	public void run () {
		System.out.println("Starting!");
		while(cnt<200)
		{
			ins();
		}
	}
	
}


class CounterRun implements Runnable {
	private int cnt;
	private void ins() {
		cnt=cnt+1;
		System.out.println(Thread.currentThread().getName()+": "+cnt);
	}
	CounterRun() {
		cnt=10;
	}
	public void run () {
		System.out.println("Starting!");
		while(cnt<20)
		{
			ins();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("收到，马上关");
				return;
			}
		}
	}
	
}

class SleepyCounter implements Runnable  {
	private int cnt;
	public volatile boolean finish=false;
	private void ins() {
		cnt=cnt+1;
		System.out.println(Thread.currentThread().getName()+": "+cnt);
	}
	SleepyCounter() {
		cnt=10;
	}

	public synchronized void run () {
		if(finish)return;
		notify();
		while(cnt<200)
		{
			if(Thread.interrupted()==true)
			{
				System.out.println("收到，马上关");
				return;
			}
			ins();
		}
		cnt=0;
	}
	
	
}

public class CounterApp
{
	public static void pleaseFinish(SleepyCounter s) {
		s.finish=true;
	}
	public static void main(String[] args) {
		SleepyCounter c1=new SleepyCounter();
		Thread th1=new Thread(c1);
		Thread th2=new Thread(c1);
		th1.start();
		th2.start();
	}
}
