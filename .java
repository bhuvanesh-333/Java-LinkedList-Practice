package collections;

import java.util.Iterator;
import java.util.LinkedList;

class a{
	public static void disaply() {
		LinkedList<String> aa=new LinkedList<String>();
		aa.add("bhuvi");
		aa.add("qwe");
		aa.add("asd");
		aa.add("erd");
		
		
		Iterator<String> b=aa.iterator();
		while(b.hasNext()) {
			System.out.print(b.next());
			System.out.print(" ");
		}
		
		for(String i:aa) {
			System.out.print(i);
			System.out.print(" ");
		}
			
		
	}
}

class b{
	public static void display() {
	 LinkedList<Integer> b=new LinkedList<Integer>();
	 for(int i=0;i<15;i++) {
		 b.add(i);
	 }
	 
	 // result print
	 for (int j:b) {
		 System.out.print(j);
		 System.out.print(" ");
	 }
	}
}

public class arraylist {

	public static void main(String[] args) {
		a.disaply();
		System.out.println();
		b.display();

	}

}
