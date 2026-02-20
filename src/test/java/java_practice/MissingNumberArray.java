package java_practice;

public class MissingNumberArray {

	public static void main(String[] args) {
		//Array should not have duplicate
		// Array no need to be in sorted order
		// values should be in range
		int a1[]= {1,2,3,5};
		int sum1=0,sum2=0;
		for(int value:a1)
		{
			sum1=sum1+value;
		}
		System.out.println(sum1);
		
		for(int i=1;i<=5;i++)
		{
			sum2=sum2+i;
		}
		int missNo=sum2-sum1;
		System.out.println("Missing No is: "+missNo);
		

	}

}
