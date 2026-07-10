package Collect;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsTest {
	public static void main(String[] args) {
		List<Integer> li=new ArrayList<Integer>();
		li.add(12);
		li.add(45);
		li.add(24);
		li.add(20);
		li.add(39);
		li.add(10);
		li.add(1);
		
		Collections.sort(li);
		Collections.reverse(li);
		for(Integer val:li) {
			System.out.println(val);
		}
		
		Collections.unmodifiableList(li);
		
		List<Integer> synlist=Collections.synchronizedList(li);
		
		Set<Integer> set=new HashSet<Integer>();
		Set<Integer> synset=Collections.synchronizedSet(set);
		
		HashMap<Integer, String> map=new HashMap<Integer, String>();
		Map<Integer, String> synmap=Collections.synchronizedMap(map);
		
		List<Integer> list=Arrays.asList(12,34,65,36,24,11,35,57,84);
		
		Integer arr[]= {12,45,26,74,34,74,2,90,001,45,23};
		List<Integer> list2=Arrays.asList(arr); // converts array into list
		
		Object[] arr2=list2.toArray(); // convert list to array
		
		/*System.out.println(synlist);
		System.out.println(synset);
		System.out.println(synmap);
		System.out.println(list);
		System.out.println(arr);
		System.out.println(list2);
		System.out.println(arr2); */
	}

}
