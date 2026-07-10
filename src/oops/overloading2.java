package oops;

public class overloading2 {
	public void test(int id) {
		System.out.println("int value:"+id);
	}
	public void test(String name) {
		System.out.println("sting value:"+name);
	}
	public void test(char ch) {
		System.out.println("charecter value:"+ch);
	}
	public void test(double n) {
		System.out.println("double value:"+n);
	}
	public void test(float num) {
		System.out.println("float value:"+num);
	}
	public static void main(String[] args) {
		overloading2 v2=new overloading2();
		v2.test("vijay");
		v2.test('p');
		v2.test(12.87);
		v2.test(200);
		v2.test(12.45f);
		
	}
	

}
