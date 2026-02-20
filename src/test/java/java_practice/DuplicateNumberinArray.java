package java_practice;

public class DuplicateNumberinArray {

	public static void main(String[] args) {
       
		//Aprroach 1
		boolean flag=true;
		String str[]= {"java","C","CPP","Java"};
		for(int i=0;i<str.length;i++)
		{
			for(int j=i+1;j<str.length;j++)
			{
				if(str[i]==str[j])
				{
					System.out.println("Duplicate string is: "+str[i]);
					flag=true;
				}
			}
		}
		if(flag==true)
		{
			System.out.println("Duplicate string not Found");
		}

	}

}
