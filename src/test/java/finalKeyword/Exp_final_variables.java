package finalKeyword;

class test
{
	final int x = 100;
}

public class Exp_final_variables {

	public static void main(String[] args) 
	{
		test tx = new test();
		//tx.x = 200; we cannot change the variable value
		System.out.println(tx.x);

	}

}
