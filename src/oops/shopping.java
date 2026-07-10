package oops;

public class shopping {
	public void payment(int amount,String paymenttype) {
		System.out.println("amount:"+amount+" payment type:"+paymenttype);
	}
	public void payment(int amount,String paymenttype,String upiid) {
		System.out.println("amount:"+amount+" payment type:"+paymenttype+" upi id:"+upiid);
	}
	public void payment(int amount,String paymenttype,long cardno) {
		System.out.println("amount:"+amount+" payment type:"+paymenttype+" card no:"+cardno);
	}
	public static void main(String[] args) {
		shopping s=new shopping();
		s.payment(10000, "cash");
		s.payment(20000,"upi ", "73957394739");
		s.payment(30000, "card",89654616846516l);
	}

}
