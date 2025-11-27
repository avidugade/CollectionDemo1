package com.tka.july18;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import com.tka.july13.Map;

public class Example {
	
	public static void main(String [] args) {
		
		HashMap< String, List<String>>movies_db = new HashMap<>();
		
		List<String> Chava_List = Arrays.asList("vk", "rm",  "AK");
		List<String> Animal_List = Arrays.asList("RK", "RM", "BD","Anil Kapoor");
		
		
		movies_db.put("Chava",Chava_List );
		movies_db.put("Animal",Animal_List );
		
		Set<String> n_names = movies_db.keySet();
		System.out.println(n_names);
		
		for(String names : movies_db.keySet()) {
			
			System.out.println(names + "--->"+movies_db.get(names));
			
		}
		
		for(String S : movies_db.get(n_names)) {
			System.out.println(S);
			if(S.equals("BD")) {
				System.out.println(n_names);
			}
		}
		
	}

}
