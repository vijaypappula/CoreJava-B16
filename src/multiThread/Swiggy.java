package multiThread;

public class Swiggy extends Thread{
	@Override
	public void run() {
		order();
	}
	// static - class level lock
	public static synchronized void order() {
		for(int i=0;i<10;i++) {
			System.out.println("order id:"+Thread.currentThread().getId());
		}
	}
public static void main(String[] args) {
	Swiggy s1=new Swiggy(); 	// object level lock - s1
	Thread t1=new Thread(s1);
	t1.start();
	Thread t2=new Thread(s1);
	t2.start();
	
	Swiggy s2=new Swiggy(); 	// object level lock - s2
	Thread t3=new Thread(s2);
	t3.start();
	Thread t4=new Thread(s2);
	t4.start();
	
}
}
