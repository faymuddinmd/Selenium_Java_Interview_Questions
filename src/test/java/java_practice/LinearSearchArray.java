package java_practice;

import java.util.Scanner;

public class LinearSearchArray {

	public static void main(String[] args) {
		int a[]= {20,40,50,10,9};
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the no. want to search");
		int num=sc.nextInt();
		boolean flag=true;
		for(int i=0;i<a.length;i++)
		{
			if(num==a[i])
			{
				System.out.println("entered no. we found it");
				flag=false;
				break;
			}
		}
		if(flag==true)
		{
			System.out.println("We didnt found Element");
		}

	}

}
