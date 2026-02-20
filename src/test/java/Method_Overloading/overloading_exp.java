package Method_Overloading;

class Bank
{
	double roi()
	{
	return 1.1;
	}
}
class SBI extends Bank
{
	double roi()
	{
	return 11.1;
	}
}

class ICICI extends Bank
{
	double roi()
	{
	return 11.1;
	}
}


public class overloading_exp {

	public static void main(String[] args) 
	{
		Bank obj1 = new Bank();
		System.out.println(obj1.roi());
		ICICI obj2 = new ICICI();
		System.out.println(obj2.roi());

	}

}
