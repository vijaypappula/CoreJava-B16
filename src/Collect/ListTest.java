package Collect;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class ListTest {
	public void arrayListTest() {
		List<Integer> al=new ArrayList<Integer>();
		                   al.add(10);
		                   al.add(20);
		                   al.add(30);
		                   al.add(null);
		                   al.add(null);
		                  //al.remove(2);
		                   al.add(2, 55);
		                   
		                   
		         for(int i=0;i<al.size();i++) {
		        	 System.out.println(al.get(i));
		         }
		         System.out.println("==================================");
		         for(Integer val:al) {
		        	 System.out.println(val);
		         }
	}
	public void LinkedListTest() {
		List<String> ll=new LinkedList<String>();
						   ll.add("sai");
						   ll.add("kumar");
						   ll.add("lokesh");
						   ll.add("vijay");
						   ll.add("gopi");
						   ll.add("gopi chand");
						   ll.add(5, "sagar");
						   //ll.remove();
						   for(String var:ll) {
							   System.out.println(var);
						   }
		
	} 
	public void vectortest() {
		List<Integer> v=new Vector<Integer>();
		                v.add(10);
		                v.add(20);
		                v.add(30);
		                v.add(40);
		                v.add(50);
		     for(int val:v) {
		    	 System.out.println(val);
		     }
	}
	public static void main(String[] args) {
		ListTest lt=new ListTest();
		      lt.arrayListTest();
			//  lt.LinkedListTest();
				//lt.vectortest();
	}

}
																																										