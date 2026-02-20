package ErrorHandle;

import java.util.Scanner;

public class ErrorException {

	public static void main(String[] args) {
		/* Example 1 for Arithmetic Exception
		System.out.println("Program is started");
		System.out.println("Program is inprogress");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		System.out.println(100/num);*/
		
		//Example 2 for Array IndexOutofBoundException
		/*int a[]=new int[5];
		System.out.println("Program is started");
		System.out.println("Program is inprogress");
		System.out.println("Enter the number for Array position");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		System.out.println("Enter the Position of Array");
		int pos = sc.nextInt();
		a[pos]=num;
		System.out.println(a[pos]);*/
		// Example 3 for NumberFormatException
		String s="welcome";
		int value=Integer.parseInt(s);
		System.out.println(value);
		System.out.println("Program is going to complete");
		System.out.println("Program is finished");
		
	}

}
