package NormalPrograms;

public class cntNoDigits {

	public static void main(String[] args) 
	{
		// Online Java Compiler
		// Use this editor to write, compile and run your Java code online

		
		     
		     int num=12345;
		     int d;
		     int cnt=0;
		     while(num!=0)
		     {

		         cnt++;
		         num=num/10;
		     }
		     System.out.println("no of digits are : "+cnt);
		      
		    }
		}

	