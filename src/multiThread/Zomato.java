package multiThread;

public class Zomato implements Runnable{

	@Override
	public void run() {	//running
		// TODO Auto-generated method stub
		order();
		//dead
	}
	public void order() {
		for(int i=0;i<10;i++) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("order id:"+Thread.currentThread().getId());
		}
			
	}
	public static void main(String[] args) {
		Zomato z=new Zomato();
		Thread t1=new Thread(z);	//born or new
		t1.start();			// Runnable
		Thread t2=new Thread(z);
		t2.start();
		t2.start();	//t2 thread is executed then it is dead then we can't re-srart the t2 thread
	}

}
