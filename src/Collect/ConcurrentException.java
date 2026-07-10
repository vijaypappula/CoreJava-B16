package Collect;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentException {
	public void onmap() {
		Map<Integer, String> map=new ConcurrentHashMap<Integer, String>();
		map.put(101, "aa");
		map.put(102, "bb");
		map.put(103, "cc");
		map.put(104, "dd");
		map.put(105, "ee");
		map.remove(105);
		for(Entry<Integer, String> entry:map.entrySet()) {
			System.out.println(entry);
		     map.remove(103);
		     map.put(106, "ff");
		    // map.put(107, null)
			//map.remove(102);
		}
		System.out.println("==========================");
	} 
	public void onlist() {
		List<Integer> list=new CopyOnWriteArrayList<Integer>();
		list.add(11);
		list.add(12);
		list.add(13);
		list.add(14);
		list.add(15);
		
		
		for(Integer val:list) {
			System.out.println(val);
			if(val==15) {
			list.add(16);
			}
		}
		System.out.println("=============================");
		
		for(Integer val:list) {
			System.out.println(val);
		}
	} 
	 
	public void onset() {
		Set<Integer> set=new CopyOnWriteArraySet<Integer>();
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(4);
		set.add(5);
		
		for(Integer val:set) {
			System.out.println(val);
			set.add(6);
			set.remove(5);
		}
		System.out.println("=================");
		
		for(Integer val:set) {
			System.out.println(val);
		}
	}
	public static void main(String[] args) {
		ConcurrentException ce=new ConcurrentException();
		ce.onmap();
		ce.onlist();
		ce.onset();
	}

}
