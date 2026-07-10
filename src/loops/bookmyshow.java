package loops;

public class bookmyshow {
	public void seatbooking() {
		String seat="silver";
		if(seat.equals("silver")) {
			System.out.println("your ticket is silver cat...");
		} else if(seat.equals("gold")) {
			System.out.println("your ticket is gold cat...");
		} else if(seat.equals("platinum")) {
			System.out.println("your ticket is platinum cat...");
		} else {
			System.out.println("your ticker is nelaticket...");
		}
	}
	public static void main(String[] args) {
		bookmyshow bms=new bookmyshow();
		bms.seatbooking();
	}

}
