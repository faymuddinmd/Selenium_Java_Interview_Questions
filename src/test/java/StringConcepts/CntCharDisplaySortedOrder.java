package StringConcepts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CntCharDisplaySortedOrder {

	public static void main(String[] args) {
		getCharCount("world is one");

	}
	
	 public static void getCharCount(String s1) 
	 {
	        char ch[] = s1.toCharArray();
	        HashMap<Character, Integer> charMap = new HashMap<>();

	        // Count occurrences of each character
	        for (char c : ch) {
	            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
	        }
	        System.out.println("printing without sorting");
	        for(char key: charMap.keySet())
	        {
	        	 System.out.println(key+ " : " +charMap.get(key));
	        	 
	        }

	       // Convert map entries into a list and sort in descending order
	        List<Map.Entry<Character, Integer>> sortedList = new ArrayList<>(charMap.entrySet());
	        sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue())); // Descending order

	        // Print sorted character counts
	        System.out.println("Character count sorted in descending order:");
	        for (Map.Entry<Character, Integer> entry : sortedList) {
	            System.out.println(entry.getKey() + " : " + entry.getValue());
	        }
	    }

}
