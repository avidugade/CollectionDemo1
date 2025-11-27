package com.tka.july12;

import java.util.HashSet;

public class Set {
	
	public static void main(String [] a) {
		
		HashSet A1 = new HashSet();
		
		A1.add(10);
		A1.add("Avi");
		A1.add('a');
		A1.add(10);
		A1.add("True");
		A1.add(10.505);
		A1.add(-10);
		A1.add("Avi");
		
		for(Object obj : A1) {
			System.out.println(obj);		}
	   }

}
