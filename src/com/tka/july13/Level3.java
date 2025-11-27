package com.tka.july13;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Level3 {
	public static void main(String [] arg) {
		Map<String , List<Student>> std10_db = new HashMap <>();
		
		List <Student> div_AList = new ArrayList<>();
		
		div_AList.add(new Student (1, "Avi" , 40));
		div_AList.add(new Student (2, "V" , 40));
		div_AList.add(new Student (4, "Avi" , 70));
		div_AList.add(new Student (5, "U" , 60));
		div_AList.add(new Student (6, "C" , 30));		
		div_AList.add(new Student (3, "S" , 90));
		
		std10_db.put("A", div_AList);
		
		System.out.println(std10_db);
		

		
List <Student> div_BList = new ArrayList<>();
		
		div_BList.add(new Student (1, "Avinash" , 40));
		div_BList.add(new Student (2, "V" , 40));
		div_BList.add(new Student (4, "Avi" , 70));
		div_BList.add(new Student (5, "UD" , 60));
		div_BList.add(new Student (6, "CR" , 30));		
		div_BList.add(new Student (3, "Shiv" , 90));
		
		std10_db.put("B", div_BList);
		
		System.out.println(std10_db);
		
		
		
		}

		
		
		
		
}

