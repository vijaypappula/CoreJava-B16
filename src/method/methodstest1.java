package method;

public class methodstest1 {
	public byte id() {
		return 127;
				
	}
	public short value() {
		return 1234;
	}
	public long num() {
		return 6281759855l;
		
	}
	public int n() {
		return 123456789;
		
	}
	public float f() {
		return 12.5f;
	}
	public double d() {
		return 55;
	}
	public boolean b() {
		return false;
	}
	public String s() {
		return "vijay";
	}
	public char ch() {
		return 'p';
	}
	
	public static void main(String[] args) {
		methodstest1 m=new methodstest1();
		byte idvalue=m.id();
		short svalue=m.value();
		long numvalue=m.num();
		int nvalue=m.n();
		float fvalue=m.f();
		double dvalue=m.d();
		boolean bvalue=m.b();
		System.out.println(idvalue);
		System.out.println(svalue);
		System.out.println(numvalue);
		System.out.println(nvalue);
		System.out.println(fvalue);
		System.out.println(dvalue);
		System.out.println(bvalue);
		String svalu=m.s();
		System.out.println(svalu);
		char chvalue=m.ch();
		System.out.println(chvalue);
	
	}

}
