package NormalPrograms;

import java.util.Scanner;

public class ArrayElementSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int n= sc.nextInt();
		int a[]= new int[n];
		System.out.println("Enter the elements of an array");
		int index=-1,target=6;
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
			{
				index=i;
				break;
			}
		}
		if(index==-1)
		System.out.println("Element is not found");
		else
			System.out.println("Element is found at : "+index);

	}

}
