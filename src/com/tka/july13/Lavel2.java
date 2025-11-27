package com.tka.july13;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Lavel2 {
	
	public static void main(String [] a) {
		
		Map<Integer ,  studentdb> studentdb = new LinkedHashMap();
		
//		studentdb.put(11, "Avi");
//		studentdb.put(22, "Avi");
//		studentdb.put(33, "Avi");
		
		studentdb.put(1, new studentdb(1,"Avinash"));
		studentdb.put(2, new studentdb(5,"Shivam"));
		studentdb.put(3, new studentdb(10,"Cr"));
		studentdb.put(4, new studentdb(15,"Ud"));
		studentdb.put(5, new studentdb(1,"Avinash"));
		

		
		System.out.println( studentdb);
		
		System.out.println( );
		
		System.out.println( studentdb.get(2));
		System.out.println( );
		System.out.println( studentdb.get(3).getRoll());
		System.out.println( );
		System.out.println( studentdb.get(3).getName());
		
		System.out.println(studentdb.keySet() );
		System.out.println( );
		Set<Integer> roll = studentdb.keySet();
		System.out.println( );
		
//		for(int r: roll) {
//			System.out.println(r);
//			
//		}
		
		for (int r: studentdb.keySet()) {
			if(r < 5)
			System.out.println(studentdb.get(r).getRoll()+ "--->"+studentdb.get(r).getName());
			
		}
		

		
	}

}
