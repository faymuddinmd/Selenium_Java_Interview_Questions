package StaticExplaination;

public class staticDes {

	int a = 5;
	static int c = 9;
	void m1()
	{
		System.out.println("m1 without static");
	}
	
	static void m2()
	{
		System.out.println("m2 with static method");
	}
	
	void normal()
	{
		System.out.println("Normal method ");
	}
	
	void m()
	{
		System.out.println(a);
		System.out.println(c);
		m2();
		normal();
	}
	public static void main(String[] args) 
	{
		//System.out.println(c);
		//m2();
		staticDes obj = new staticDes();
		obj.m();
		
		

	}

}
