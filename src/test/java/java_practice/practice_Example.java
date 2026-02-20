package java_practice;

import java.util.Scanner;

public class practice_Example {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int fact=1;
		while(num>1)
		{
			fact = num*fact;
			num--;
		}
		System.out.println("Fact number is: "+fact);
		
		
		
	}

}
