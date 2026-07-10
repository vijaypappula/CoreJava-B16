package oops;

public class unknown {
	public static void main(String[] args) {
		AccountHolder a1=new AccountHolder();
		AccountHolder aa=new AccountHolder(101, "java", 24684, 10000);
		//System.out.println(aa.accountid+" "+aa.holdername+" "+aa.accountnumber+" "+aa.balance);
		
		AccountHolder a2=new AccountHolder();
		a2.setAccountid(102);
		a2.setAccountnumber(123456);
		a2.setHoldername("vijay");
		a2.setBalance(200000);
		
		System.out.println(a2.getAccountid());
		System.out.println(a2.getAccountnumber());
		System.out.println(a2.getHoldername());
		System.out.println(a2.getBalance());
		
		a2.setBalance(250000);
		System.out.println(a2.getBalance());
	}

}
