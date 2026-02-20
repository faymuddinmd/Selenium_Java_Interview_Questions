package java_practice;

import java.util.Scanner;

public class sum_of_digits {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the Number to sum");
		int n = sc.nextInt();
		int a = n,i,sum=0;
		while(a>0)
		{
			i=a%10;
			sum = i+sum;
			a=a/10;
		}
		System.out.println("Sum of Digits are: "+sum);
		
		

	}

}
