package java_practice;

import java.util.Scanner;

public class RevNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		/* 1st way
		int rev=0, d;
		while(num !=0)
		{
			d=num%10;
			rev=(rev*10)+d;
			num = num/10;
		}*/
		
		// 2nd way that is StringBuffer class
		
		/*StringBuffer sb = new StringBuffer(String.valueOf(num));
		StringBuffer rev=sb.reverse();
		System.out.println("rev number is: "+rev);*/
		
		// 3rd way is StringBuilder class
		
		StringBuilder sbl = new StringBuilder();
		sbl.append(num);
		StringBuilder rev = sbl.reverse();
		System.out.println("rev number is: "+rev);

	}

}
