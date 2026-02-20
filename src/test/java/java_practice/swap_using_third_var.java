package java_practice;

public class swap_using_third_var {

	/*public static void main(String[] args) 
	{
		// TODO Auto-generated method stub input a=2, b=3
		// output a=5, b=2
      int a=200,b=50,c=0;
      
     	
      c=a;//c=2, a=2
      a=b;// a=3,b=3
      b=c; // b=2,c=2
      
      System.out.println("a= "+a);
      System.out.println("b= "+b);
		

	}*/
	public static void main(String[] args)
	{   // using temp third var
		int a =2, b=3;
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("a value is"+a);
		System.out.println("b value is"+b);
		// without using third var
		int x=6, y=5;
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println("x value is"+x);
		System.out.println("y value is"+y);
		
	}

}
