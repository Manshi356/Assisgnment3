package p1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.TreeMap;

public class Ques5 {
     public static void main(String[] args) {
		TreeMap<Integer,String> tm1 = new TreeMap<>();
		TreeMap<Integer,String> tm2= new TreeMap<>(Comparator.reverseOrder());
		TreeMap<Integer,String> tm3= new TreeMap<>(tm1);
		TreeMap<Integer,String> tm4= new TreeMap<>(new HashMap<>());
		
		tm1.put(1, "A");
		tm1.put(2, "B");
		tm1.put(3, "C");
		
		System.out.println(tm1.firstKey());
		System.out.println(tm1.lastKey());
		System.out.println(tm1.ceilingKey(2));
		System.out.println(tm1.floorKey(2));
		System.out.println(tm1.higherKey(1));
		System.out.println(tm1.lowerKey(3));
		System.out.println(tm1.pollFirstEntry());
		System.out.println(tm1.pollLastEntry());
		System.out.println(tm1.headMap(3));
		System.out.println(tm1.tailMap(2));
		System.out.println(tm1.subMap(1, 3));
		System.out.println(tm1.size());
		System.out.println(tm1.containsKey(2));
		
		tm1.clear();
		System.out.println(tm1);
	}
}
