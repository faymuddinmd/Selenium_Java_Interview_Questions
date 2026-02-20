package StringConcepts;

public class CntMoreThanFiveLetters {

	public static void main(String[] args) {


		String str = "hello world this is faymuddin and i m good";
		String a[]=str.split(" ");
		for(String word : a)
		{
			if(word.length()>5)
				System.out.println(word);
		}

	}

}
