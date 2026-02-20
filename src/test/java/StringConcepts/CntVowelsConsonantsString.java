package StringConcepts;

public class CntVowelsConsonantsString {

	public static void main(String[] args) {
		String str = "hello";
		int vowel=0, cons=0;
		for(char ch : str.toCharArray())
		{
			if(ch>='a'&& ch<='z')
			{
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
					vowel++;
				else
					cons++;
			}
		}
		System.out.println("vowels are "+vowel + "consonents are :"+cons);
		

	}

}
