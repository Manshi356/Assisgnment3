package p1;

import java.util.Enumeration;
import java.util.Hashtable;

public class Ques4 {
         public static void main(String[] args) {
			

        	 Hashtable<Integer, String> ht1 = new Hashtable<>();
        	 Hashtable<Integer, String> ht2 = new Hashtable<>(10);
        	 Hashtable<Integer, String> ht3 = new Hashtable<>(10, 0.75f);
        	 Hashtable<Integer, String> ht4 = new Hashtable<>(ht1);
        	  
        	 ht1.put(1, "A");
        	 ht1.put(2, "B");
        	 ht1.put(3, "C");
        	  
        	 System.out.println(ht1.get(2));
        	 System.out.println(ht1.containsKey(3));
        	 System.out.println(ht1.containsValue("A"));
        	 
        	 ht1.remove(1);
        	 ht1.replace(2, "B");
        	 
        	 System.out.println(ht1.size());
        	 System.out.println(ht1.isEmpty());
        	 
        	 Enumeration<Integer> keys = ht1.keys();
        	 while(keys.hasMoreElements())
        		 System.out.println(keys.nextElement()+" ");
        	 
        	 Enumeration<String> values = ht1.elements();
        	 while(values.hasMoreElements())
        		 System.out.println(values.nextElement()+" ");
        	 
        	 ht1.clear();
        	 System.out.println("\n" + ht1);
        	 
		}
}
