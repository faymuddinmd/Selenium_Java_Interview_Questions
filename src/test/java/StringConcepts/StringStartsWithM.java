package StringConcepts;

public class StringStartsWithM {

	public static void main(String[] args) {
		String str = "Mohammad named the meeting TP2 Interview Schedule  Manual QA  Mohammad";
		
		String str1[]=str.split(" ");
		// Starts with M or m
		/*for(String word : str1 )
		{
			if(word.startsWith("m")|| word.startsWith("M"))
			System.out.println(word);
			
		}*/
		// Ends with d or D
		for(String word : str1)
		{
			if(word.endsWith("d")|| word.endsWith("D"))
				System.out.println(word);
		}

	}

}
