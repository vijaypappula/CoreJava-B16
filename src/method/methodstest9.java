package method;

public class methodstest9 {
	int total;
	int totalbill;
	int finalbills;
	public int mobiles() {
		int mi=5000;
		int vivo=5000;
		total=mi+vivo;
		return total;
		
	}
	public int electronics() {
		int tv=1000;
		int fan=2000;
		total=tv+fan;
		return total;
	}
	public int  cloths() {
		int pant=900;
		int tshort=500;
		total=pant+tshort;
		return total;
	}
	public void finalbill() {
		int mobilebill=mobiles();
		System.out.println("your mobile bill:"+mobilebill);
		int mobilediscount=discount(mobilebill,"mobiles");
		System.out.println("mobile discount amount is:"+mobilediscount);
		totalbill=mobilebill-mobilediscount;
		System.out.println("after discount mobile bill is:"+totalbill);
		int mobilegst=gst(totalbill,"mobiles");
		System.out.println("gst amount is:"+mobilegst);
		finalbills=totalbill+mobilegst;
		System.out.println("finall bill is:"+finalbills);
		int electronicsbill=electronics();
		System.out.println("your electronics bill is:"+electronicsbill);
		int electronicsdiscount=discount(electronicsbill,"electronices");
		System.out.println("electronics discount amount is:"+electronicsdiscount);
		totalbill=electronicsbill-electronicsdiscount;
		System.out.println("after discount electronics bill is:"+totalbill);
		int elegst=gst(totalbill,"electronices");
		System.out.println("gst amount is:"+elegst);
		finalbills=totalbill+elegst;
		System.out.println("final bill is:"+finalbills);
		int clothsbill=cloths();
		System.out.println("your cloths bill is:"+clothsbill);
		int clothsdiscount=discount(clothsbill,"cloths");
		System.out.println("cloths discount amount is:"+clothsdiscount);
		totalbill=clothsbill-clothsdiscount;
		System.out.println("after discount  cloths bill is:"+totalbill);
		int clothsgst=gst(totalbill,"cloths");
		System.out.println("gst amount is:"+clothsgst);
		finalbills=totalbill+clothsgst;
		System.out.println("final bill is:"+finalbills);
		
	}

	public int  discount(int bill, String cat) {
		int discountpercent=0;
		int discountamt=0;
		if(cat.equals("mobiles")) {
			discountpercent=10;
			discountamt=bill*discountpercent/100;
			
		} else if(cat.equals("electronices")) {
			discountpercent=20;
			discountamt=bill*discountpercent/100;
		} else if(cat.equals("cloths")) {
			discountpercent=30;
			discountamt=bill*discountpercent/100;
			
		}
		
		return discountamt;
	}
	public int gst(int pere,String cats) {
		int gstpercent=0;
		int gstamount=0;
		if(cats.equals("mobiles")) {
			gstpercent=10;
			gstamount=pere*gstpercent/100;
		} else if(cats.equals("electronices")) {
			gstpercent=12;
			gstamount=pere*gstpercent/100;
		} else if(cats.equals("cloths")) {
			gstpercent=15;
			gstamount=pere*gstpercent/100;
		}
		return gstamount;
	}
		
	public static void main(String[] args) {
		methodstest9 m9=new methodstest9();
		m9.finalbill();
	}

}
