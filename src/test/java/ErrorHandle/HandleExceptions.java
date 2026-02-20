package ErrorHandle;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {
		/* Example 1 for Arithmetic Exception
		System.out.println("Program is started");
		System.out.println("Program is inprogress");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		try 
		{
		System.out.println(100/num);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		 System.out.println("invalid input");
		}*/
		
		//Example 2
		String str=null;
		try
		{
		System.out.println(str.length());
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("exception throw");
		}
		System.out.println("Program is going to complete");
		System.out.println("Program is finished");
		

	}

}
