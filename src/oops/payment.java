package oops;

public class payment implements gpay, paytm {

	
	public void coins() {
		System.out.println("you win 10 coins");
		
	}

	
	public void srachcards() {
		System.out.println("you win the srachcards");
		
	}
	public static void main(String[] args) {
		payment p=new payment();
		p.coins();
		p.srachcards();
	}

} 