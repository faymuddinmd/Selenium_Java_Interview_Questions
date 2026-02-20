package StringConcepts;

public class StringRev_I_Love_Java {

	public static void main(String[] args) {
		String str = "I Love Java";
		String a[]=str.split("\\s+");
		
		String reverse = "";
		for(String word : a)
		{
			String rev = "";
			for(int i = word.length()-1;i>=0;i--)
			{
				rev = rev+word.charAt(i);
			}
			reverse = reverse+rev+" ";
			
		}
		
		System.out.println(reverse);

	}

}
