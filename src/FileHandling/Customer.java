package FileHandling;

import java.io.Serializable;

public class Customer implements Serializable {

	
	private static final long serialVersionUID = 6281759855L;
	int cid;
	String name;
	long cardnum;
	static int cvv;
	static int pin;
	public Customer(int cid, String name, long cardnum, int cvv, int pin) {
		super();
		this.cid = cid;
		this.name = name;
		this.cardnum = cardnum;
		this.cvv = cvv;
		this.pin = pin;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getCardnum() {
		return cardnum;
	}
	public void setCardnum(long cardnum) {
		this.cardnum = cardnum;
	}
	public int getCvv() {
		return cvv;
	}
	public void setCvv(int cvv) {
		this.cvv = cvv;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", name=" + name + ", cardnum=" + cardnum + ", cvv=" + cvv + ", pin=" + pin
				+ "]";
	}
	
}
