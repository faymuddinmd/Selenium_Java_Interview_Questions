package NormalPrograms;

import java.util.Arrays;

public class ArraySecondSmallestSecondLargestNumber {

	public static void main(String[] args) {
		int a[]= {2,1,3,4,5,8,2,5};
		Arrays.sort(a);
		int small=a[0],secondsmall=-1;
		int large=a.length-1,secondlarge=-1;
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>small)
			{	secondsmall=a[i];
			break;
			}
		}
		for(int i=a.length-2;i>0;i--)
		{
			if(a[i]<large)
			{
				secondlarge=a[i];
				break;
				
			}
		}
		System.out.println("Second small no is: "+secondsmall+" Second largest no: "+secondlarge);

	}

}
