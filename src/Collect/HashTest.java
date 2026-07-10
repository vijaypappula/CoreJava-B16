package Collect;

public class HashTest {
	// if the content is same always hash code will be same
	// == - compares to the hash code
	// .equals - compares to the content
	public static void main(String[] args) {
		Integer i=10;
		System.out.println(i.hashCode());
		
		String s="vijay";
		System.out.println(s.hashCode());
		
		String s1="kumar";
		System.out.println(s1.hashCode());
		
		String s2="vijay";
		System.out.println(s2.hashCode());
		
		System.out.println(s1.hashCode()==s2.hashCode());
		System.out.println(s.hashCode()==s2.hashCode());
		
		System.out.println(s.equals(s2));
	
	}

}
