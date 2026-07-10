package Collect;

public class Employee {
	int id;
	String name;
	int salary;
	
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}


	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.id=101;
		e1.name="vijay";
		e1.salary=50000;
		System.out.println(e1.id+" "+e1.name+" "+e1.salary);
		System.out.println("--------------------------------------------");
		System.out.println(e1);
		Employee e2=new Employee();
		e2=e1;	// object to object copying is shallow copy
		System.out.println("e2 reference::"+e2);
		 
		Employee e3=new Employee();		// variable to variable copying is deep copy
		e3.id=e1.id;
		e3.name=e1.name;
		e3.salary=e1.salary;
		System.out.println("e3 reference::"+e3);
	}

}
