package p1;

import java.util.ArrayList;
import java.util.Arrays;

public class Ques1 {
	public static void main(String[] args) {
		
	
    ArrayList<String> a1 = new ArrayList<>();
    ArrayList<String> a2 = new ArrayList<>();
    ArrayList<String> a3 = new ArrayList<>();
    
    a1.add("A");
    a1.add("B");
    a1.add("C");
    a1.add(1,"X");
    a1.addAll(Arrays.asList("D","E"));
    System.out.println(a1.get(2));
    a1.set(2, "Y");
    System.out.println(a1.contains("B"));
    System.out.println(a1.indexOf("C"));
    System.out.println(a1.lastIndexOf("C"));
    
    a1.remove("X");
    a1.remove(0);
    System.out.println(a1.size());
    System.out.println(a1.isEmpty());
    a1.ensureCapacity(10);
    a1.trimToSize();
    Object[] arr = a1.toArray();
    System.out.println(Arrays.toString(arr));
    a1.clear();
    System.out.println(a1);
}
}