package Classes_Java;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		//creation of objects
		Employee emp1 = new Employee(); // obj1
		Employee emp2 = new Employee();
		emp1.eid= 101;
		emp1.ename = "Mohammad Faymuddin";
		emp1.sal = 25000;
		emp1.job = "Test Engineer";
		emp1.display();
		
		emp2.eid = 102;
		emp2.ename = "Gopal vutukri";
		emp2.job = "Team Lead";
		emp2.sal = 30000;
		emp2.display();

	}

}
