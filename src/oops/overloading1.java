package oops;

public class overloading1 {
	public void test() {
		System.out.println("zero perameters...");
	}
	public void test(int n) {
		System.out.println("one perameter"+"\n"+" n value is:"+n);
	}
	public void test(int n,String name) {
		System.out.println("two perameters..."+"\n"+" n value is:"+n+"\n"+"name is:"+name);
	}
	public void test(String name,char ch,int n) {
		System.out.println("three perameters..."+"\n"+"name is:"+name+"\n"+"charecter is:"+ch+"\n"+"n value is:"+n);
	}
	public static void main(String[] args) {
		overloading1 v1=new overloading1();
		v1.test();
		v1.test(10);
		v1.test(20,"vijay");
		v1.test("vijay", 'p', 30);
	}

}
