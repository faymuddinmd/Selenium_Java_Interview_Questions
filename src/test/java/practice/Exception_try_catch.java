package practice;

public class Exception_try_catch {

	public static void main(String[] args) 
	{
		try
		{
			int a[]= null;
			System.out.println(a[0]);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

      
	}

}
