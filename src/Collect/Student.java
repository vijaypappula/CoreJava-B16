package Collect;



public class Student implements Cloneable {
	int id;
	String name;
	
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}


	public static void main(String[] args) throws CloneNotSupportedException {
		Student s1=new Student();
		s1.id=100;
		s1.name="vijay";
		System.out.println(s1);
		Student s2=s1;
		System.out.println("s2 : "+s2);
		
		Student s3=(Student) s1.clone();	// it gives more performance
		System.out.println("s3 : "+s3);
		System.out.println(s3.getClass());
	}
	

}
