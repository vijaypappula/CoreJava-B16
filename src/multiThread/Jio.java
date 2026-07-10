package multiThread;

public class Jio extends Thread {
	@Override
	public synchronized void run() {	//synchronized - it allows only one thread at a time
		for(int i=0;i<10;i++) {
			System.out.println("thread id:: "+Thread.currentThread().getId());
		}
	}
	public static void main(String[] args) {
		Jio j=new Jio();
		Thread t1=new Thread(j);
		t1.start();
		
		Thread t2=new Thread(j);
		t2.start();
		
		Thread t3=new Thread(j);
		t3.start();
	}

}
