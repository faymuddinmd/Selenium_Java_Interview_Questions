package StringConcepts;

public class RemoveDuplicateString {

	public static void main(String[] args) {
	
		/*String str ="selenium";
		String rev = "";
		for(int i=0;i<str.length();i++)
		{
			String ch=""+str.charAt(i);
			if(rev.contains(ch))
			{
				continue;
			}
			rev=rev+ch;
		}
		System.out.println(rev);*/
		
		String str = "automation";
		String rev ="";
		for(char ch: str.toCharArray())
		{
			if(rev.indexOf(ch)==-1)
			{
				rev=rev+ch;
			}
		}
		System.out.println(rev);

	}

}
