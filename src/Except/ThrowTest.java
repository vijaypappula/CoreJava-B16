package Except;

public class ThrowTest {
	public void m1() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("m1 method...");
	}
	public void m2() throws InterruptedException {
		System.out.println("m2 method...");
		m1();
	}
	public void m3() throws InterruptedException {
		System.out.println("m3 method...");
		m1();
	}
	public static void main(String[] args) throws InterruptedException {
		ThrowTest tt=new ThrowTest();
		tt.m1();
	}
	

}
