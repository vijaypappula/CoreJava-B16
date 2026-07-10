package StringHandling;

public class StringTest3 {
	public static void main(String[] args) {
		String s="YourJavaSTOp";
		System.out.println(s.length());
		System.out.println(s.charAt(7));
		System.out.println(s.compareTo("java"));
		System.out.println(s.concat(" java"));
		System.out.println(s.endsWith("p"));
		System.out.println(s.equals("yourjavastop"));
		System.out.println(s.equalsIgnoreCase("yourjavastop"));
		System.out.println(s.hashCode());
		System.out.println(s.indexOf('v'));
		
		String s2=" ";
		System.out.println(s2.isBlank());
		System.out.println(s2.isEmpty());
		
		System.out.println(s.replace('T', 't'));
		System.out.println(s.startsWith("y"));
		
		char[] ch=s.toCharArray();
		System.out.println(ch);
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		String s3="your java stop";
		String[] arr=s3.split(" ");
		for(String val:arr) {
			System.out.println(val);
		}
	}

}
