package com.arrays;

import java.util.HashMap;

public class Example {

	// student : id, name
	// marks : id, mark(1 to 100)
	// count of students who have scored marks > 90

//	select count(*) from student
//	inner join marks
//	where (mark > 90) asc
	
	public static void main(String[] args) {
		String s = "Java is a beautiful language to work with.";
		
		s = s.replaceAll(" ", "");
		// J:1, a:5,...
		
		int length = s.length();
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0;i<length;i++) {
			
			Character ch = s.charAt(i);

			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}else {
				map.put(ch, 1);
			}
		}
	}

}
