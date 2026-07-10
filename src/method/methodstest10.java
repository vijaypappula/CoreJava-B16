package method;

public class methodstest10 {
	String name="vijay";
	static int num=10;
	public void test1() {
		int n=2893;
		System.out.println(n +"\n"+"instance method..." );
	}
	public static void test2() {
		System.out.println("static method...");
	}
	public static void main(String[] args) {
		methodstest10 m10=new methodstest10();
		m10.test1();
		System.out.println(m10.name);
		methodstest10.test2();
		System.out.println(methodstest10.num);
	}
	

}
