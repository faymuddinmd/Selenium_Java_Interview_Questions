package java_practice;

public class SumOfElementsArray {

	public static void main(String[] args) {
		int a[]= {1,2,3,5,6};
		int length=a.length;
		int sum=0;
		//Approach 1
		/*for(int i=0;i<length;i++)
		{
			sum = sum+a[i];
		}
		
		System.out.println(sum);*/
		
		// Approach 2
		// Enhanced for loop
		for(int x:a)
		{
			sum=sum+x;
		}
		System.out.println(sum);

	}

}
