package oops;

public class hdfc extends cred{
	public void moneytransfor() {
		System.out.println("money transfor");
	}
	@Override
	public void upiPay() {
		System.out.println("upi payment");
	}
	public void cheques() {
		System.out.println("cheques");
	}
	public static void main(String[] args) {
		hdfc h=new hdfc();
		h.moneytransfor();
		h.upiPay();
		h.civilscore();
		h.paymentprocess();
	}

}
