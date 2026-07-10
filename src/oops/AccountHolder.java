package oops;

public class AccountHolder {
	//private properties
	private int accountid;
	private String holdername;
	private int accountnumber;
	private int balance;
	
	
	
	public AccountHolder() {
		super();
		// TODO Auto-generated constructor stub
	}
	public AccountHolder(int accountid, String holdername, int accountnumber, int balance) {
		super();
		this.accountid = accountid;
		this.holdername = holdername;
		this.accountnumber = accountnumber;
		this.balance = balance;
	}
	// public setters and getters
	public int getAccountid() {
		return accountid;
	}
	public void setAccountid(int accountid) {
		this.accountid = accountid;
	}
	public String getHoldername() {
		return holdername;
	}
	public void setHoldername(String holdername) {
		this.holdername = holdername;
	}
	public int getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	 
	

}
