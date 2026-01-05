package p1;

import java.util.Enumeration;
import java.util.Vector;

public class Ques2 {
     public static void main(String[] args) {
    	 Vector<Integer> v1 = new Vector<>();
         Vector<Integer> v2 = new Vector<>(5);
         Vector<Integer> v3 = new Vector<>(5, 3);
         Vector<Integer> v4 = new Vector<>(v1);
         
         v1.add(10);
         v1.add(20);
         v1.add(30);
         v1.addElement(40);
         
         System.out.println(v1.firstElement());
         System.out.println(v1.lastElement());

         v1.insertElementAt(25, 2);
         v1.removeElement(10);
         v1.removeElementAt(1);

         System.out.println(v1.size());
         System.out.println(v1.capacity());
         System.out.println(v1.contains(30));

         v1.setElementAt(100, 0);
         System.out.println(v1.get(0));

         Enumeration<Integer> e = v1.elements();
         while (e.hasMoreElements())
        	 System.out.print(e.nextElement() + " ");

         v1.clear();
         System.out.println("\n" + v1);
	}
}
