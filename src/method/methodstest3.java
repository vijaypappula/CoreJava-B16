package method;

public class methodstest3 {
	public int moblies() {
		int mi=25000;
		int realme=20000;
		return mi+realme;
	}
	public int elecronics() {
		int hp=55000;
		int dell=53000;
		return hp+dell;
	}
	public double money() {
		double credit=5400.53;
		double debit=2300.74;
		return credit-debit;
	}
	public double totalbill() {
		int mbill=moblies();
		int elebill=elecronics();
		double totalmoney=money();
		return mbill+elebill+totalmoney;
	}
	public static void main(String[] args) {
		methodstest3 m3=new methodstest3();
		double totalbills=m3.totalbill();
		System.out.println("final bill is:"+totalbills);
		
	}

}
