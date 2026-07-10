package Collect;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	// set - it doesn't allow duplicates
	// hash - it doesn't follow insertion order
	public void hashsettest() {
		Set<Integer> hs=new HashSet<Integer>();
		hs.add(10);
		hs.add(34);
		hs.add(25);
		hs.add(45);
		hs.add(55);
		hs.add(null);
		
		for(Integer val:hs) {
			System.out.println(val);
		}
	}
	
	public void linkedhashset() {
		Set<String> ls=new LinkedHashSet<String>();
		ls.add("vijay");
		ls.add("raju");
		ls.add("manoj");
		ls.add(null);
		ls.add("babu");
		
		for(String val:ls) {
			System.out.println(val);
		}
	}
	
	public void treeset() {
		Set<Integer> ts=new TreeSet<Integer>();
		ts.add(78);
		ts.add(69);
		//ts.add(null); // tree set doesn't allow the null values
		ts.add(58);
		ts.add(29);
		ts.add(78);
		
		for(Integer val:ts) {
			System.out.println(val);
		}
	}
	
	public static void main(String[] args) {
		SetTest st=new SetTest();
		st.hashsettest();
		st.linkedhashset();
		st.treeset();
	}

}
