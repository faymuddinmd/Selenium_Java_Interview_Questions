package java_practice;

import java.util.Scanner;

public class count_no_digits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int a=n, count=0,rem;
		while(a>0)
		{
			count++;
			a=a/10;
			
		}
		System.out.println("No of digits are: "+count);

	}

}
