package java_practice;

import java.util.Scanner;

public class NoEventAndOddDigitsNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int oddcnt=0,evencnt=0;
		while(num>0)
		{
			if(num%2==0)
				evencnt++;
			else
				oddcnt++;
			num=num/10;
		}
		System.out.println("odd count are : "+ oddcnt+ "Even count are: "+evencnt);
		
		

	}

}
