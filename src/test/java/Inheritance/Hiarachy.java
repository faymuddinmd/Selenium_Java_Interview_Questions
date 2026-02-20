package Inheritance;

class parent
{
	int a = 100;
	
	void parallelprint()
	{
		System.out.println(a);
	}
}

class child1 extends parent
{
	int b =900;
	void rhombusprint()
	{
		System.out.println(b);
	}
}

class child2 extends parent
{
	int c = 1600;
	void squareprint()
	{
		System.out.println(c);
	}
}

public class Hiarachy {

	public static void main(String[] args) 
	{
		child2 obj = new child2();
		obj.parallelprint();
		obj.squareprint();
		

	}

}
