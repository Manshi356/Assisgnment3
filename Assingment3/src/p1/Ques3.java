package p1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Ques3 {
    public static void main(String[] args) {
		HashMap<Integer, String> hm1 = new HashMap<>();
		HashMap<Integer, String> hm2 = new HashMap<>(10);
		HashMap<Integer, String> hm3 = new HashMap<>(10, 0.75f);
		HashMap<Integer, String> hm4 = new HashMap<>(hm1);
		
		hm1.put(1, "A");
		hm1.put(2, "B");
		hm1.put(3, "C");
		hm1.putIfAbsent(4, "D");
		
		System.out.println(hm1.get(2));
		System.out.println(hm1.containsKey(3));
		System.out.println(hm1.containsValue("A"));
		
		hm1.remove(1);
		hm1.replace(2,"BB");System.out.println();
		
		Set<Integer> Keys = hm1.keySet();
		Collection<String> values = hm1.values();
		Set<Map.Entry<Integer,String>> entries = hm1.entrySet();
		
		System.out.println(Keys);
		System.out.println(values);
		System.out.println(entries);
		
		hm1.clear();
		System.out.println(hm1);
	}
}
