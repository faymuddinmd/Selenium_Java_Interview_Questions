package NormalPrograms;

public class sumOfDigits {

	public static void main(String[] args) { 
	     int num=12345;
	     int sum=0,d;
	     while(num!=0)
	    {
	        d=num%10;
	        sum=sum+d;
	        num=num/10;
	    }
	     System.out.println("sum of digits are : "+sum);
	      
	}

}
