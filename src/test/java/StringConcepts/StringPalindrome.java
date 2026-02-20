package StringConcepts;

public class StringPalindrome {

	public static void main(String[] args) {
		String str = "madam";
		System.out.println("is Palindrome : "+isPalindrome(str));

	}
	public static boolean isPalindrome(String a)
	{
		for(int i=0,j=a.length()-1;i<j;i++,j--)
		{
			if(a.charAt(i)!=a.charAt(j))
			{
				return false;
			}
		}
		return true;
	}

}
