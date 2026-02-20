package Classes_Java;

public class Student 
{
	int smarks;
	String sname;
	char sgrade;
	String sroll;
	
	void printData()
	{
	  System.out.println(smarks+ " "+sname+" "+sgrade+" "+sroll);
	}
	
	void studentdata(int marks, String name, char grade, String roll)
	{
		int smarks=marks;
		String sname = name;
		char sgrade = grade;
		String sroll = roll;
	}
	Student(int marks, String name, char grade, String roll)
	{
		int smarks = marks;
		String sname = name;
		char sgrade = grade;
		String sroll = roll;
	}
	
}

