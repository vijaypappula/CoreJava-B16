package Collect;

public class child extends Parent{
	public void house() {
		System.out.println("child house...");
	}
	public void bike() { // child specific method
		System.out.println("child bike...");
	}
	public static void main(String[] args) {
		Parent p=new Parent();  // we can access only the parent data
		p.house();
		p.land();
		System.out.println("===================");
		child c=new child();  // we can access both parent and child data
		c.house();
		c.bike();
		c.land();
		System.out.println("========================");
		// super class reference =child class object;
		// we can't access sub class specific method...
		
		Parent p1=new child();
		p1.house();
		p1.land();
		//p1.bile();
	}

}
