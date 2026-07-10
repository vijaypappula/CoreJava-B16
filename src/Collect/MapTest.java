package Collect;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class MapTest {
	public void hashmaptest() {
		Map<Integer, String>  map=new HashMap<Integer, String>();
		map.put(1, "vijay");
		map.put(2, "raju");
		map.put(3, "gopi");
		map.put(4, "babu");
		map.put(5, "manoj");
		map.put(6, "chintu");
		map.put(null, "raju");
		map.put(null, "vijay");
		map.put(7, null);
		map.put(8, null);
		
		for(Entry<Integer, String> entry :map.entrySet()) {
			//System.out.println(entry);
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
	}
	public void Linkedhashmap() {
		// it follows the insertion order
		Map<Integer, String> map=new LinkedHashMap<Integer, String>();
		map.put(1, "vijay");
		map.put(2, "gopi");
		map.put(3, "raju");
		map.put(4, "mahesh");
		map.put(5, "lokesh");
		map.put(6, "manoj");
		map.put(null, null);
		map.put(7, null);
		
		for(Entry<Integer, String> entry:map.entrySet()) {
			System.out.println(entry);
			
		}
	}
	
	public void treemaptest() {
		// it follows the sorting order
		Map<String, String> map=new TreeMap<String, String>();
		map.put("vi123", "vijay");
		map.put("go123", "gopi");
		map.put("ra123", "raju");
		map.put("ma123", "mahesh");
		map.put("lo123", "lokesh");
		map.put("ma123", "manoj");
		//map.put(null, null);
		map.put("nu123", null);
		
		for(Entry<String, String> entry:map.entrySet()) {
			System.out.println(entry);
		}
	}
	
	public void hashtabletest() {
		//it doen't allow the null key and null value   
		Map<Integer, String> ht=new Hashtable<Integer, String>();
		ht.put(1, "vijay");
		ht.put(3, "gopi");
		ht.put(5, "lokesh");
		ht.put(11, "manoj");
		ht.put(12, "aa");
		ht.put(4, "bb");
		ht.put(7, "ajay");
		ht.put(9, "mahesh");
		//ht.put(null, "raju");
		//ht.put(11, null);
		
		for(Entry<Integer, String> entry:ht.entrySet()) {
			System.out.println(entry);
		}
	}
	
	
	
	public static void main(String[] args) {
		MapTest mt=new MapTest();
		mt.hashmaptest();
		//mt.Linkedhashmap();
		//mt.treemaptest();
		//mt.hashtabletest();
	}

}
