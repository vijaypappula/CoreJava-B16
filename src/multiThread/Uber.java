package multiThread;

public class Uber extends Thread{
	@Override
	public void run() {
		order();
	}
	public void order() {
		synchronized (this) {
		for(int i=0;i<10;i++) {
			System.out.println("loop - 1:: "+Thread.currentThread().getId());
		}
		}
		for(int i=0;i<10;i++) {
			System.out.println("loop - 2:: "+Thread.currentThread().getId());
		}
		
	}
	public static void main(String[] args) {
		Uber u=new Uber();
		Thread t1=new Thread(u);
		t1.start();
		Thread t2=new Thread(u);
		t2.start();
		Thread t3=new Thread(u);
		t3.start();
	}

}
