//immutable class
package StringHandling;
// final class
public final class Employee {
		// private and final variables
	private final int id;
	private final String name;
	private final long salary;
	
	// to initialize the data
	public Employee(int id, String name, long salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	// read the data - using getter
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public long getSalary() {
		return salary;
	}
	
	public static void main(String[] args) {
		Employee e1=new Employee(101, "vijay", 50000);
		System.out.println(e1.id+" "+e1.name+" "+e1.salary);
		System.out.println(e1.getId()+" "+e1.getName()+" "+e1.getSalary());
	}
	
	
	
	

}
