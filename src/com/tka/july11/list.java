package com.tka.july11;


import java.util.ArrayList;
public class list {
	
	public static void main(String [] a) {
		
		ArrayList <Integer>al = new ArrayList<>();
		ArrayList <String>A1 = new ArrayList<>();
		
		al.add(20000);
		al.add(33999);
		al.add(33999);
		al.add(33999);
		al.add(33999);
		
		A1.add("avi");
		A1.add("ud");
		A1.add("shiv");
		A1.add("cr");
		A1.add("cr");
		
		System.out.println(al);
		System.out.println(al.size());
		
		System.out.println(A1);
		System.out.println(A1.size());
		
		for(int i = 0; i < al.size();i++) {
			
			System.out.println(al.get(i)+"-->"+ A1.get(i));
		}
		for (int i : al) {
			
			System.out.println(i);
			
		}
		
		
		
		
	}
	
	

}
