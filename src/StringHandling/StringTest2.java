package StringHandling;

public class StringTest2 {
	public static void main(String[] args) {
		String s1="vijay";
		String s2=new String("raju");
		
		String s3="raju";
		String s4=new String("vijay");
		
		String s5="manoj";
		String s6=new String("raju");
		String s7=new String("gopi");
		String s8="gopi";
		
		String s9="vijay";
		
		// == - compares the object references
		System.out.println(s1==s9);
		System.out.println(s1==s4);
		System.out.println(s2==s6);
		System.out.println(s3==s6);
		System.out.println(s7==s8);
		System.out.println("==================");
		
		// .equals - compares the content - it doens't care about objects are same or not
		System.out.println(s1.equals(s4));
		System.out.println(s1.equals(s9));
		System.out.println(s2.equals(s6));
		System.out.println(s6.equals(s7));
		System.out.println(s7.equals(s8));
	}

}
