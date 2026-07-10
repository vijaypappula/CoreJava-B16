package loops;

public class Switchtest {
	public static void main(String[] args) {
		int day=2;	//initialization
		switch(day) {
		case 1:
			System.out.println("Day-1 monday");
			break;
		case 2:
			System.out.println("Day-2 tuesday");
			break;
		case 3:
			System.out.println("Day-3 wednesday");
			break;
		case 4:
			System.out.println("Day-4 thursday");
			break;
		case 5:
			System.out.println("Day-5 friday");
			break;
		case 6:
			System.out.println("Day-6 saturday");
			break;
		case 7:
			System.out.println("Day-7 sunday");
			break;
		default:
			System.out.println("invalid day...");
		}
	}

}
