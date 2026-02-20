package NormalPrograms;

import java.util.Scanner;

public class ArrayMaxMini {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int n = sc.nextInt();
		int a[]=new int [n];
		System.out.println("Enter the elements of an array");
		for(int i=0;i<n; i++)
		{
			a[i]=sc.nextInt();
		}
		int max=a[0], mini=a[0];
		
		for(int i=0;i<n;i++)
		{
			if(a[i]>max)
				max=a[i];
				else if(a[i]<mini)
					mini=a[i];
		}
		System.out.println("max no: "+max+" mini no: "+mini);
		

	}

}
