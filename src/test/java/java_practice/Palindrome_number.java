package java_practice;

import java.util.Scanner;

public class Palindrome_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check palindrom");
		int num = sc.nextInt();
		int a = num;
		int rev=0,d;
		while(num>0)
		{
			d = num%10;
			rev=(rev*10)+d;
			num=num/10;
		}
		System.out.println("rev value is : "+rev);
		
		if(a==rev)
		{
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not a Palindrome");

	}

}
