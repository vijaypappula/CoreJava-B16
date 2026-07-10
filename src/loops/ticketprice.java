package loops;

public class ticketprice {
	public void ticketcost() {
		int ticket=330;
		if(ticket<=50) {
			System.out.println("nelaticket...");
		} else if(ticket>=50 && ticket<=100) {
			System.out.println("your ticket is silver cat...");
		} else if(ticket>100 && ticket<=200) {
			System.out.println("your ticket is gold cat...");
		} else if(ticket>200 && ticket<=300) {
			System.out.println("your ticket is platinum cat...");
		} else {
			System.out.println("balckeny");
		}
		
	}
	public static void main(String[] args) {
		ticketprice tp=new ticketprice();
		tp.ticketcost();
	}

}

//discount - bill<1000=no discount  bii-1000-5000 =10%, 5000-10000=20%, 10000-25000=30%, 25000<  =35%