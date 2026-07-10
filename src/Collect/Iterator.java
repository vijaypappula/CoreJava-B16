package Collect;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Iterator {
	public void itrTest() {
		List<Integer> li=new ArrayList<Integer>();
		li.add(24);
		li.add(12);
		li.add(10);
		li.add(57);
		li.add(48);
		
		for(Integer val:li) {
			System.out.println(val);
		}
		System.out.println("======================");
		//arrange into a proper sequence and return
		java.util.Iterator<Integer> itr=li.iterator();
		
		
		// hasNext() - it verifies wither the element is present or not
		while(itr.hasNext()) {
			System.out.println(itr.next());
			// next() - retrives the element
		}
		
		
		
	}
	
	public void listItertest() {
		//list iterator traverse the data from forward direction to backward direction...
		List<Integer> li=new ArrayList<Integer>();
		li.add(24);
		li.add(12);
		li.add(10);
		li.add(57);
		li.add(48);
		
		ListIterator<Integer> listitr=li.listIterator();
		
		while (listitr.hasNext()) {
			System.out.println(listitr.next());
			
		}
		System.out.println("===============================");
		
		while (listitr.hasPrevious()) {
			System.out.println(listitr.previous());
			
		}
		
	}
	
	public void enumeratetest() {
		
		// to iterate the lagacy classes
		
		Vector<Integer> v=new Vector<Integer>();
		v.add(24);
		v.add(12);
		v.add(10);
		v.add(57);
		v.add(48);
		
		Enumeration<Integer> en=v.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
			
		}
		
	}
	
	
	public static void main(String[] args) {
		Iterator it=new Iterator();
		//it.itrTest();
		//it.listItertest();
		it.enumeratetest();
	}

}
