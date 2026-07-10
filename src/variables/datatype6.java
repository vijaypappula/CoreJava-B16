package variables;

public class datatype6 {
	int n=23;
	double b;
	String s="vijay";
	public void demo() {
		System.out.println(n);
		System.out.println(b);
		n=37;
		System.out.println(n);
		n=34;
		System.out.println(n);
		b=23.5;
		System.out.println(b);
		b=34;
		System.out.println(b);
		System.out.println(s);
		s="hello";
		System.out.println(s);
	}
	public static void main(String[] args) {
		datatype6 d6=new datatype6();
		d6.demo();
	}

}
