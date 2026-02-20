package NormalPrograms;

public class CheckPrimeOrNot {

	public static void main(String[] args)
	{
		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter to check number");
		int num=sc.nextInt();*/
		
		for(int num = 1;num<=100;num++)
		{
			if(isPrime(num))
		{
			System.out.print(num+ ",");
		}
		else
		{
			//System.out.println("Not a Prime number: "+num);
		}
	}
}
	public static boolean isPrime(int n)
	{
		if(n<2)
			return false;
		for(int i =2; i<=Math.sqrt(n);i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
	

}
