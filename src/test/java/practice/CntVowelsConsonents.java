package practice;

public class CntVowelsConsonents {

	public static void main(String[] args) {


		String str = "Human Beings";
		str = str.toLowerCase();
		int vowel=0, conso=0;
		for(char ch:str.toCharArray())
		{
			if(ch>='a' && ch<='z')
			{
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				{
					vowel++;
				}
				else
				{
					conso++;
				}
			}
			
		}
		
		System.out.println("vowels cnt: "+vowel);
		System.out.println("consonants cnt: "+conso);
		

	}

}
