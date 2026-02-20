package StringConcepts;

public class String_I_Love_Java {

	public static void main(String[] args) {
		String str = "I Love Java";
		String a[]=str.split("\\s+");
		String rev = "";
		for(int i=a.length-1;i>=0;i--)
		{
			rev=rev+a[i]+" ";
		}
		
		System.out.println(rev);

	}

}
