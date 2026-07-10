package oops;

public class finaltest1 extends finaltest2 {
	int id=10;
	@Override 
	public void test() {
		System.out.println("test1  method...");
		System.out.println("id value:"+id);
		id=30;
		System.out.println("id value..."+id);
	}
	public static void main(String[] args) {
		finaltest1 f1=new finaltest1();
		f1.test();
		System.out.println(f1.id);
	}

}
