package StringConcepts;

public class stringStarsWithVowels {

	public static void main(String[] args) {
		String str ="Hello java ello world world is green";
		String a[]=str.split("\\s+");
		
		for(String ch : a)
		{
			if(ch.matches("(?i)^[AEIOU].*"))
				System.out.println(ch);
		}

	}

}
