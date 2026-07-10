package method;

public class methodstest6 {
	int total;
	public int mobiles() {
		int mi=48934;
		int vivo=288355;
		total=mi+vivo;
		return total;
	}
	public int tv() {
		int lg=24679;
		int moto=54966;
		int samsong=25415;
		total=lg+moto+samsong;
		return total;
	}
	public int cloths() {
		int tshort=500;
		int pant=900;
		int bleazer=30000;
		total=tshort+pant+bleazer;
		return total;
	}
	public int laptops() {
		int hp=50000;
		int dell=4500;
		total=hp+dell;
		return total;
		
	}
	public void finall() {
		int mbill=mobiles();
		int tvbill=tv();
		int clothsbill=cloths();
		int laptopbill=laptops();
		total=mbill+tvbill+clothsbill+laptopbill;
		System.out.println("finall bill:"+total);
		
	}
	public static void main(String[] args) {
		methodstest6 m6=new methodstest6();
		m6.finall();
	}

}
