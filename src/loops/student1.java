package loops;

public class student1 {
	public void marks() {
		int marks=110;
		if(marks<35) {
			System.out.println("student failed..");
		} else if(marks>=40 && marks<50) {
			System.out.println("student pass in 3st grade...");
		} else if(marks>=50 && marks<70) {
			System.out.println("student pass in 2nd grade...");
		} else if(marks>=70 && marks>=100) {
			System.out.println("student pass in 1st grade...");
		}
		else {
			System.out.println("student just pass..");
		}
	}
	public static void main(String[] args) {
		student1 s1=new student1();
		s1.marks();
	}

}
