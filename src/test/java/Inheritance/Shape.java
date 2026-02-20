package Inheritance;

public class Shape {
	int x=10;
	void m1()
	{
		System.out.println("testing m1");
	}
}

class child1 extends Shape
{
	int y=20;
	void m2()
	{
		System.out.println("testing m2");
	}
	
}
class child2 extends Shape
{
	int z=90;
	void m3()
	{
		System.out.println("testing m3");
	}
	public static void main(String[] args)
	{
		child2 obj = new child2();
	}
}
