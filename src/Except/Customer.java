package Except;

public class Customer {
	
	int balance=1000;
	public void fundstransfer(int bill) {
	if(balance>=bill) {
		System.out.println("transaction success...");
		
	}else {
		System.out.println("transaction faild...");
		//throw new insufficientfundsException();
		throw new insufficientfundsException("check your balance...");
	}
	}
	public static void main(String[] args) {
	Customer c=new Customer();
	c.fundstransfer(1100);
		
	}

}
