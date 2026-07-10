
package StringHandling;

public class StringTest1 {
	public static void main(String[] args) {
		// String - Objective type
		// String - class
		// String - Immutable class
		// String - character array - collection of character
		
		String s1="vijay";
		System.out.println(s1);
		
		char [] ch= {'v','i','j','a','y'};
		
		String s2=new String(ch);
		System.out.println(s2);
		
		String s3="java";	//variable - literal
		System.out.println(s3);
		
		String s4=new String(s3);	// object - new object
		System.out.println("s4="+s4);
	}

}
