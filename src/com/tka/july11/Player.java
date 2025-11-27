package com.tka.july11;

import java.util.Vector;
import java.util.ArrayList;
import java.util.LinkedList;

public class Player {
	
	public static void main(String [] a) {
		
		ArrayList <String>MI = new ArrayList<>();
		
		Vector <Integer>Run = new Vector<>();
		
		LinkedList<Integer>JN = new LinkedList();
		
		MI.add("Rohit Sharma");
		MI.add("Virat Kohli");
		MI.add("Shreyash Iyer ");
		MI.add("Sky");
		MI.add("Tilak");
		MI.add("Hardik Pandya");
		MI.add("Ravindra");
		MI.add("Axar Patil");
		MI.add("KulDeep");
		MI.add("Arshdeep");
		MI.add("Boom");
		
		Run.add(19000);
		Run.add(27000);
		Run.add(7000);
		Run.add(9000);
		Run.add(2300);
		Run.add(3000);
		Run.add(7000);
		Run.add(6000);
		Run.add(4000);
		Run.add(1000);
		Run.add(1000);
		
		
	   JN.add(45);
	   JN.add(18);
	   JN.add(37);
	   JN.add(63);
	   JN.add(03);
	   JN.add(65);
	   JN.add(8);
	   JN.add(12);
	   JN.add(13);
	   JN.add(14);
	   JN.add(93);
	   
		
		
		
		
		System.out.println(MI);
		System.out.println(MI.get(0));
		System.out.println(MI.size());
		
		for(int i =0; i < MI.size(); i++) {
			System.out.println( JN.get(i)+" -> "+ MI.get(i)+" --> "+ Run.get(i)  );
		}
		
//		for(String i : MI) {
//			System.out.println(i);
//		}
		
		System.out.println(Run);
		System.out.println(JN);


		
		
	}

}
