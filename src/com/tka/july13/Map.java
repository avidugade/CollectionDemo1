package com.tka.july13;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Map {
	
	public static void main(String [] a) {
		
		HashMap<String ,Integer>population = new HashMap();
		
		population.put("India" , 1420000000);
		population.put("Canada" , 9000000);
		population.put("Shri Lanka" , 10000000);
		population.put("China" , 132000000);
		population.put("Canada" , 90000000);
		population.put("India" , 420000000);
		
		System.out.println(population);
		System.out.println(population.keySet());
		System.out.println(population.values());
		
		
		System.out.println();
		
		LinkedHashMap<String ,Integer>population2 = new LinkedHashMap();
		
		
		population2.put("India" , 1420000000);
		population2.put("Canada" , 9000000);
		population2.put("Shri Lanka" , 10000000);
		population2.put("China" , 132000000);
		population2.put("Canada" , 90000000);
		population2.put("India" , 420000000);
		
		System.out.println(population2);
		System.out.println(population2.keySet());
		System.out.println(population2.values());
		
		System.out.println();
		
		TreeMap<String ,Integer>population3 = new TreeMap();
		
		population3.put("India" , 1420000000);
		population3.put("Canada" , 9000000);
		population3.put("Shri Lanka" , 10000000);
		population3.put("China" , 132000000);
		population3.put("Canada" , 90000000);
		population3.put("India" , 420000000);
		
		System.out.println(population3);
		System.out.println(population3.keySet());
		System.out.println(population3.values());

	}
	

}
