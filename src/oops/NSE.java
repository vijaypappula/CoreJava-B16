package oops;

public abstract class NSE {
	//hide the un-necessary data- abstract methods
	//show the necessary data- normal methods
	public void stocksinfo() {
		System.out.println("infosysy, tcs, hindalco, zomato, bajaj, jio");
	}
	public void ipo() {
		System.out.println("blinkit, zepto, instamart, flipkart, amazon");
	}
	public void holidays() {
		System.out.println("aug 15, dec 25, may 1st, jan26...");
	}
	public abstract void brokeragecharges();//data hiding
	public NSE() {
		System.out.println("constoctor...");
	}
	{
		System.out.println("instance block...");
	}
	static{
		System.out.println("static block...");
	}
	

}
