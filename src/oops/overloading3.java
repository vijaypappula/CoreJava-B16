package oops;

public class overloading3 {
	public void test(char n,String name) {
		System.out.println("char value is:"+n+"\n"+"string value is:"+name);
	}
	public void test(String name,char n) {
		System.out.println("string valueis:"+name+"\n"+"char value is:"+n);
	}
	public static void main(String[] args) {
		overloading3 v3=new overloading3();
		v3.test('p', "vijay");
		v3.test("vijay",'p');
	}

}
