package method;

public class methodstest8 {
	int total;
	int discountprice;
	int finalbill;
	public int mobiles(int discount) {
		int mi=20000;
		int vivo=30000;
		total=mi+vivo;
		discountprice=total*discount/100;
		finalbill=total-discountprice;
		System.out.println("total bill:"+total+"\n"+"your discount is:"+discount+"%"+"\n"+"discount price :"+discountprice);
		return finalbill;
		
	}
	public int electronices(int discounts) {
		int tv=25000;
		int laptop=50000;
		total=tv+laptop;
		discountprice=total*discounts/100;
	    finalbill=total-discountprice;
	    System.out.println("total bill:"+total+"\n"+"your discount is:"+discounts+"%"+"\n"+"discount price :"+discountprice);
		return finalbill;
	}
	public int cloths(int discountsis) {
		int pant=900;
		int tshort=500;
		total=pant+tshort;
		discountprice=total*discountsis/100;
		finalbill=total-discountprice;
		System.out.println("total bill:"+total+"\n"+"your discount is:"+discountsis+"%"+"\n"+"discount price :"+discountprice);
		return finalbill;
		
	}
	public void totalbill(String name) {
		int mobilesbill=mobiles(10);
		int elebill=electronices(15);
		int clothsbill=cloths(20);
		System.out.println("total mobile bill:"+mobilesbill);
		System.out.println("total electronices bill:"+elebill);
		System.out.println("total cloths bill:"+clothsbill);
		System.out.println(name);
	}
	public static void main(String[] args) {
		methodstest8 m8=new methodstest8();
		m8.totalbill("are you happy");
	}

}
