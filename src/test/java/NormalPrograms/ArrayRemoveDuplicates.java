package NormalPrograms;

import java.util.Arrays;

public class ArrayRemoveDuplicates {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,3,2,4};
		int length = RemoveDuplicate(a);
		for(int i=0;i<length;i++)
		{
			System.out.println(a[i]+" ");
		}

	}
	public static int RemoveDuplicate(int a[])
	{
		Arrays.sort(a);
		int j=0;
		for(int i=1;i<a.length;i++)
		{
			if(a[j]!=a[i])
			{
				j++;
				a[j]=a[i];
			}
		}
		return j+1;
	}

}
