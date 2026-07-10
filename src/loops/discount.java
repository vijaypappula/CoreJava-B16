package loops;
//discount - bill<1000=no discount  bii-1000-5000 =10%, 5000-10000=20%, 10000-25000=30%, 25000<  =35%
public class discount {
	public void discounts() {
		
		int bill=5000;
		int total;
		int finalbill;
		int discounts1;
		if(bill<1000) {
			System.out.println("no discount");
		} else if(bill>=1000 && bill<5000) {
			System.out.println("you have 10% discount");
			discounts1=10;
			total=(bill*discounts1)/100;
			finalbill=bill-total;
			System.out.println("your bill:"+bill);
			System.out.println("discount amount:"+total);
			System.out.println("final bill:"+finalbill);
			
		} else if(bill>=5000 && bill<10000) {
			System.out.println("you have 20% discount");
			discounts1=20;
			total=(bill*discounts1)/100;
			finalbill=bill-total;
			System.out.println("your bill:"+bill);
			System.out.println("discount amount:"+total);
			System.out.println("final bill:"+finalbill);
		} else if(bill>=10000 && bill<=25000) {
			System.out.println("you have 30% discount");
			discounts1=30;
			total=(bill*discounts1)/100;
			finalbill=bill-total;
			System.out.println("your bill:"+bill);
			System.out.println("discount amount:"+total);
			System.out.println("final bill:"+finalbill);
		} else {
			System.out.println("you have 35% discount");
			discounts1=35;
			total=(bill*discounts1)/100;
			finalbill=bill-total;
			System.out.println("your bill:"+bill);
			System.out.println("discount amount:"+total);
			System.out.println("final bill:"+finalbill);
			
		}
		
	}
	public static void main(String[] args) {
		discount dc=new discount();
		dc.discounts();
	}

}
