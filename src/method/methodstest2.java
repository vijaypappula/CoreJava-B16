package method;

public class methodstest2 {
	public int mobiles() {
		int mi=600;
		int realme=1300;
		int total=mi+realme;
		return total;
	}
	public double sum() {
		double a=12.5;
		double b=7.7;
		double sumof=a-b;
		return sumof;
	}
	public int hp() {
		int i5=50000;
		int i7=70000;
		int diff=i7-i5;
		return diff;
	}
	public String networks() {
		String s1="airtel";
		String s2="gio";
		String s3=s1+" "+s2;
		return s3;
	}
	public String names() {
		String sn1="hello";
		String sn2="vijay";
		String sn3=sn1+" "+sn2;
		return sn3;
	}
	
		
	
	
	public static void main(String[] args) {
		methodstest2 m1=new methodstest2();
			int mbill=m1.mobiles();
			double sub=m1.sum();
			int diffe=m1.hp();
			String s4=m1.networks();
			String sn4=m1.names();
			System.out.println("mobile bill:"+mbill);
			System.out.println("subctaction:"+sub);
			System.out.println("laptop total:"+diffe);
			System.out.println("what you want:"+s4);
			System.out.println("name"+sn4);
			double totalbill=mbill+sub+diffe; // total bill= mobile+sum+hp
			String totalname=sn4+" which network you lick "+sn4;
			System.out.println("total bill:"+totalbill);
			System.out.println(totalname);
		}
	}


