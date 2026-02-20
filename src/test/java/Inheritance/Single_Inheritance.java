package Inheritance;

class A
{
	int a =5;
	void display()
	{
	
		System.out.println(a);
	}
}
class B extends A
{
	int b = 10;
	void show()
	{
		System.out.println(b);
	}
}

class C extends B
{
	int c =15;
	void visible()
	{
		System.out.println(c);
	}
}

public class Single_Inheritance 
{
	public static void main(String[] args) 
	{
		B obj = new B();
		System.out.println(obj.a);
		obj.show();
		C obj1 = new C();
		obj1.a=100;
		obj1.b=200;
		obj1.c=300;
		
		obj1.visible();
		obj1.show();
		obj1.display();

	}

}
