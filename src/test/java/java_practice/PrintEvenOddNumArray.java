package java_practice;

public class PrintEvenOddNumArray {

	public static void main(String[] args) {

		int a[]= {5,3,2,1,7,8};
		System.out.println("Even no in an array");
		for(int x: a)
		{
			if(x%2==0)
				System.out.println(x);
			
		}

		System.out.println("Odd No in an array");
		for(int x: a)
		{
			if(x%2!=0)
				System.out.println(x);
			
		}

	}

}
