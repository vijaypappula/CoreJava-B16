package loops;

public class DoWhiletest {
	public static void main(String[] args) {
		//even the condition fails, it will execute at least once
		int i=10;	//initialization
		do {
			System.out.println(i);	//execution
			i++;	//increment
		}while(i<10);	//condition  
	}

}
