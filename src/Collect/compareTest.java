package Collect;

public class compareTest {
	public static void main(String[] args) {
	Integer a=10;
	Integer b=20;
	Integer c=10;
	System.out.println(a.compareTo(b)); // 10 compare 20;    lesser -1
	System.out.println(b.compareTo(a)); // 20 compare 10;    greater +1
	System.out.println(c.compareTo(a)); // 10 compare 10;    equal   0
	}

}
