package StringConcepts;

public class RemoveDuplicateWordString 
{
	public static void main(String[] args)
	{
		String str = "faymuddin is tallest man faymuddin is good faymuddin";
		String rev="";
		String ch[]=str.split(" ");
		for(String word: ch)
		{
		  if(rev.indexOf(word)==-1)
		  {
			  rev = rev+word+" ";
		  }
		}
		System.out.println(rev);
	}

}
