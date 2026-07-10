package multiThread;

public class Airtel extends Thread{	//extends thread class
	@Override
	public void run() {	//override the run method
		for(int i=1;i<10;i++) {
			System.out.println("run method..."+Thread.currentThread().getId());
			
		}
		
	}
	public static void main(String[] args) {
		Airtel a= new Airtel();	//create a class object
		Thread t1=new Thread(a);	//create a thread object
		       t1.start();	//start the thread using start method
		 Thread t2= new Thread(a);
		        t2.start();
		 Thread t3=new Thread(a);
		        t3.start();
	}

}
