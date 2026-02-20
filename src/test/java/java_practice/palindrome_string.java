package java_practice;

public class palindrome_string {

	public static void main(String[] args) {

      String str = "madam";
      String str1=str;
      String rev = "";
      int length = str.length();
      for (int i=length-1;i>=0;i--)
      {
    	  rev=rev+str.charAt(i);
      }
      if(str1.equals(rev))
      {
    	System.out.println("String is palindrome");  
      }
      else
      {
    	  System.out.println("Not a Palindrome");
      }

	}

}
