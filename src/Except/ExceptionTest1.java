package Except;

public class ExceptionTest1 {
	public void arithemetic() {
		System.out.println("arithemetic start...");
		try {
			int i=100;
			int j=0;
			int k=i/j;
			System.out.println(k);
		}catch (ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("arithemetic end...");
	}
	public void nullpointer() {
		System.out.println("nullpointer start...");
		try {
		int i=10;
		Integer j=null;
		int k=i+j;
		System.out.println(k);
		}catch (NullPointerException e) {
			e.printStackTrace();
		}
		System.out.println("nullpointer end...");
	}
	public void numberformat() {
		System.out.println("number format start...");
		try {
		String val="1234a";
		Integer i=Integer.valueOf(val);
		System.out.println(i);
		}catch(NumberFormatException e) {
			e.printStackTrace();
		}
		System.out.println("number format end...");
	}
	public void interrupt() {
	// array index out of bounds
		for(int i=0;i<10;i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	public static void main(String[] args) {
		ExceptionTest1 et1=new ExceptionTest1();
		//et1.arithmetic();
		//et1.nullpointer();
		//et1.numberformat();
		et1.interrupt();
	}
}