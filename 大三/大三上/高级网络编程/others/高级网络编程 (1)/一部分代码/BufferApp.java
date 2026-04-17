

class Buffer { 
	private int [] buf;   // buffer storage 
	private int last;  // last occupied position 
	public Buffer(int sz) { 
		buf= new int[sz];
		last = 0; 
	} 
	public boolean isFull() { return(last == buf.length); }
	public boolean isEmpty() { return (last == 0); }
	
	public synchronized void put(int c) { 
		while (isFull()) { 
			try { 
				wait(); 
			} 
			catch(InterruptedException e) { } 
		} 
		buf[last++] = c; 
		notify();
	}
	public synchronized int get() { 
		while (isEmpty()) { 
			try { 
				wait(); 
			} 
			catch(InterruptedException e) { } 
		} 
		int c = buf[0]; 
		System.arraycopy(buf, 1, buf, 0, --last); 
		notify(); 
		return c; 
	}

}

class Producer implements Runnable { 
	private Buffer buffer;
	public Producer(Buffer b) { 
		buffer = b; 
	} 
	public void run() { 
		for (int i=0; i<=50; i++) { 
			System.out.println("put "+i);
			buffer.put(i);     
		} 
	} 
}

class Consumer implements Runnable { 
	private Buffer buffer; 
	public Consumer(Buffer b) { 
		buffer = b;
	} 
	public void run() { 
		for (int i=0; i<=50; i++) { 
			System.out.println("receive: "+buffer.get());     
		} 
	} 
}
public class BufferApp {
	public static void main(String[] args) {
		Buffer buf=new Buffer(4);
		Producer pro=new Producer(buf);
		new Thread(pro).start();
		Consumer con=new Consumer(buf);
		new Thread(con).start();
	}

}
