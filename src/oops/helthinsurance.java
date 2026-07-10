package oops;

public class helthinsurance extends insurance {
	@Override
	public void calculate(int amount,String helthhistory) {
		System.out.println("helth insurance:"+amount+" "+helthhistory);
	}
	public static void main(String[] args) {
		helthinsurance hi=new helthinsurance();
		hi.calculate(200000, "helth is good");
	}

}
