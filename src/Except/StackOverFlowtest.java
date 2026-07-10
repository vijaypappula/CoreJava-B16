package Except;

public class StackOverFlowtest {
	public void m1() {
		System.out.println("method m1...");
		m2();
	}
	public void m2() {
		System.out.println("method m2...");
		m3();
	}
	public void m3() {
		System.out.println("method m3...");
		m1();
	}
	public static void main(String[] args) {
		StackOverFlowtest s=new StackOverFlowtest();
		s.m1();
		//s.m2();
		//s.m3();
	}

}
