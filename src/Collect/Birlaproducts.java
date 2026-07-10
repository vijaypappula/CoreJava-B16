package Collect;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Birlaproducts implements Comparable<Birlaproducts> {
	int pid;
	String name;
	int price;
	public Birlaproducts(int pid, String name, int price) {
		super();
		this.pid = pid;
		this.name = name;
		this.price = price;
	}
	
	
	
	@Override
	public String toString() {
		return "Birlaproducts [pid=" + pid + ", name=" + name + ", price=" + price + "]";
	}
	@Override
	public int compareTo(Birlaproducts o) {
		return this.pid-o.pid;
		//return this.name.compareTo(o.name);
	}



	public static void main(String[] args) {
		Birlaproducts b1=new Birlaproducts(103, "idea", 20000);
		Birlaproducts b2=new Birlaproducts(105, "birlasoft", 4200);
		Birlaproducts b3=new Birlaproducts(101, "indriya",450);
		Birlaproducts b4=new Birlaproducts(102, "pantloons", 4550);
		Birlaproducts b5=new Birlaproducts(104, "vivo", 33000);
		
		List<Birlaproducts> li=new ArrayList<Birlaproducts>();
		li.add(b1);
		li.add(b2);
		li.add(b3);
		li.add(b4);
		li.add(b5);
		Collections.sort(li);
		
		for(Birlaproducts bp:li) {
			System.out.println(bp); //  it show the object address
		}
	} 



	

}
