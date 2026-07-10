package oops;

public class insurance {
	public void calculate(int amount,String history) {
		System.out.println("insurance "+amount+" "+history);
	}
public static void main(String[] args) {
	insurance i=new insurance();
	i.calculate(1000000, "good");
}
}
