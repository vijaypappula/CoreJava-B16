package method;

public class methodstest5 {
	public int sum() {
		int a=134;
		int b=380;
		int total=a+b;
		return total;
	}
	public double sub() {
		double aculbalance=35335.95;
		double debited=75.5;
		double totalbalance=aculbalance-debited;
		return totalbalance;
	}
	public void finall() {
		int total=sum();
		double totalbalance=sub();
		double totalbill=total+totalbalance;
		System.out.println("totalbalance:"+totalbalance);
		System.out.println("total bill : "+totalbill);
		
	}
	public static void main(String[] args) {
		methodstest5 m5=new methodstest5();
		m5.finall();
	}

}
