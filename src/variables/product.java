package variables;

public class product {
	int n=10;// instance variables
	
	static String name="vijay"; //static variables
	
	public static void main(String[] args) {
		product p=new product();
		System.out.println(p.n);
		
		float f=124.909f; // local variable
		System.out.println(f);
		
		System.out.println(product.name); // classname.variable
	}

}
