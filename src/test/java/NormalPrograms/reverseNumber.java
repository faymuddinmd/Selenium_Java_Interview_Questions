package NormalPrograms;

public class reverseNumber {

	public static void main(String[] args) {
		 int num =5432;
	      int a=num;
	      int d, rev=0;
	      if(a%10 == 0)
	      System.out.println("for this number its not possible");
	      else
	      {
	      while(a>0)
	      {
	          d =a%10;
	          rev=rev*10+d;
	          a=a/10;
	      }
	      
	      System.out.println(rev);
	      }

	}

}
