package NormalPrograms;

import java.util.HashMap;

public class cntCharacters {

	public static void main(String[] args) {
		String s = "marketeee"; 
		HashMap<Character, Integer> emp = new HashMap<Character, 
		Integer>(); 
		char[] ch = s.toCharArray(); 
		for (char c : ch) { 
		emp.put(c, emp.getOrDefault(c, 0)+1);
		}
		
		System.out.println(emp);

	}

}
