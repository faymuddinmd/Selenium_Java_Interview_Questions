package Classes_Java;

public class ConstructorDemo 
{
	int x;
	int y;
	
	ConstructorDemo()
	{
		x=100;
		y=200;
	}
	
	ConstructorDemo(int a, int b)
	{
		 x=a;
		 y=b;
	}

	void printdisplay()
	{
		System.out.println(x+y);
	}
	public static void main(String[] args) 
	{
		ConstructorDemo cd = new ConstructorDemo(10,5);// parameterize constructor
		ConstructorDemo cd1 = new ConstructorDemo();// Default constructor
		cd.printdisplay();
		cd1.printdisplay();
		

	}

}
