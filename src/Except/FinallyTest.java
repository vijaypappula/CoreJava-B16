package Except;

public class FinallyTest {
	// either we are getting exception or not always finally block will execute
	public void test() {
		try {
		int i=100;
		int j=0;
		int k=i/j;
		System.out.println(k);
		System.out.println("try block...");
		} catch (Exception e) {
			System.out.println("catch block...");
			e.printStackTrace();
		} finally {
			System.out.println("Finally block...");
		}
	
	}
	public static void main(String[] args) {
		FinallyTest ft=new FinallyTest();
		ft.test();
	}

}
