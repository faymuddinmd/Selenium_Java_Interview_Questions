package NormalPrograms;

public class ArrayIsPalindrome {

	public static void main(String[] args) {
		int a[]= {1,2,3,3,2,1};
		System.out.println("is Palindrome ...?"+isPalindrome(a));

	}
	public static boolean isPalindrome(int a[])
	{
		int i=0,j=a.length-1;
		while(i<j)
		{
			if(a[i]!=a[j])
				return false;
			i++;
			j--;
		}
		return true;
	}

}
