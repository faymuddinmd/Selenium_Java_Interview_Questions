package java_practice;

import java.util.Scanner;

public class CheckNumPrimeOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number prime or not");
        int num = sc.nextInt();
        int cnt=0;
        if(num>1)
        {
        	for(int i=1;i<=num;i++)
        		if(num%i==0)
        		cnt++;
   	
        }
        if(cnt==2)
        {
     	   System.out.println("entered number is Prime Number");
        }
        else
        {
        	System.out.println("Not a prime Number");
        }
		
	}

}
