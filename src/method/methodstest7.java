package method;

public class methodstest7 {
	public void t1() {
		System.out.println("zero parameters...");
	}
	public void t2(int a,int b) {
		System.out.println("a value:"+a+" b value:"+b);
		
	}
	public void t3(int x,int y) {
		int sum=x+y;
		int sub=x-y;
		System.out.println("sum:"+sum);
		System.out.println("sub:"+sub);	
	}
	public void t4(char n, String name) {
		System.out.println(n+" "+name);
		
	}
	public static void main(String[] args) {
		methodstest7 m7=new methodstest7();
		m7.t1();
		m7.t2(10,20);
		m7.t3(10, 20);
		m7.t4('p',"vijay");
	}

}
