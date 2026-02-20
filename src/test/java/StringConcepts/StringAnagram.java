package StringConcepts;

import java.util.Arrays;

public class StringAnagram {

	public static void main(String[] args) {
		String str ="listen";
		String rev = "silent";
		if(isAnagram(str,rev))
		{
			System.out.println("String is anagram");
		}
		else
		{
			System.out.println("Not Anagram");
		}
		
	}
	static boolean isAnagram(String s1, String s2)
	{
		if(s1.length()!=s2.length())
			return false;
		else
		{
			char a1[]=s1.toCharArray();
			char a2[]=s2.toCharArray();
			Arrays.sort(a1);
			Arrays.sort(a2);
			
			return Arrays.equals(a1, a2);
			
		}
		
	}

}
