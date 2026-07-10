package Collect;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TataProducts {
     int pid;
	String name;
	int price;
	public TataProducts(int pid, String name, int price) {
		super();
		this.pid = pid;
		this.name = name;
		this.price = price;
	}
	
	
	
	@Override
	public String toString() {
		return "TataProducts [pid=" + pid + ", name=" + name + ", price=" + price + "]";
	}



	public static void main(String[] args) {
		TataProducts t1=new TataProducts(103, "tata motors", 25000);
		TataProducts t2=new TataProducts(105, "tata steel", 35000);
		TataProducts t3=new TataProducts(102, "tcs", 70000);
		TataProducts t4=new TataProducts(104, "voltas", 52000);
		TataProducts t5=new TataProducts(101, "tanishq", 80000);
		
		List<TataProducts> list=Arrays.asList(t1,t2,t3,t4,t5);
		
		//Collections.sort(list, new BasedonId());
		//Collections.sort(list, new BasedonName());
		//Collections.sort(list, new BasedonPrice());
		
		String property="pid";
		
		if(property.equals("pid")) {
			
			Collections.sort(list, new BasedonId());
		} else if(property.equals("name")) {
			Collections.sort(list, new BasedonName());
			
		} else if(property.equals("price")) {
			Collections.sort(list, new BasedonPrice());
		}
		
		String ordertype="DESE";
		if(ordertype.equals("DESE")) {
			Collections.reverse(list);
		}
		
		
		
		
		for(TataProducts var:list) {
			System.out.println(var);
		}
	}

}
