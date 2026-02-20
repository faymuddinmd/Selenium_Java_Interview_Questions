package NormalPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Input: [1, 2, 2, 3, 4, 4, 4]
//Output: 1: 1, 2: 2, 3: 1, 4: 3

public class ArrayFreqencyCount {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int n = sc.nextInt();
		int a[]= new int[n];
		for(int i=0;i<n;i++)
		{
		  a[i]=sc.nextInt();	
		}
		
		System.out.println("Inputs are: ");
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+"\t");
		}
		
		HashMap <Integer, Integer>charMap = new HashMap<>();
		for(int c : a)
		{
			charMap.put(c, charMap.getOrDefault(c, 0)+1);
		}
		
		System.out.println("\n Outputs are: ");
		for(Map.Entry<Integer, Integer> entry : charMap.entrySet())
		{
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		



	}

}
