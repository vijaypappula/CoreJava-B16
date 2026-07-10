package loops;

public class Arraytest {
	public void test1() {
		int arr[]=new int[5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[4]=40;
		arr[3]=50;
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		System.out.println("=============================");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
	}
	public void test2() {
		String birlaproducts[]= {"vi","pantloons","birlsoft","indriya","ultratech"};
		System.out.println(birlaproducts[0]);
		System.out.println(birlaproducts[1]);
		System.out.println(birlaproducts[2]);
		System.out.println(birlaproducts[3]);
		System.out.println(birlaproducts[4]);
		System.out.println("====================================");
		for(int i=0;i<birlaproducts.length;i++) {
			System.out.println(birlaproducts[i]);
		}
		System.out.println("============ for each ==================");
		for(String val:birlaproducts) {
			System.out.println(val);
		}
	}
	public static void main(String[] args) {
		Arraytest at=new Arraytest();
		//at.test1();
		at.test2();
	}

}
