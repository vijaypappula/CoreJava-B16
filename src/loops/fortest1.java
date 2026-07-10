package loops;

public class fortest1 {
	// for loop
	// for(initialization;condition;increment/decrement)
	public void test() {
		for(int i=1;i<=10;i++) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		fortest1 ft1=new fortest1();
		ft1.test();
	}

}
