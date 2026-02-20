package Classes_Java;

public class StudentMain {

	public static void main(String[] args) {
		// create an object
		//Student stu1 = new Student();
		/* Approach 1 obj reference variable
		stu1.sname = "Sahera Begum";
		stu1.smarks = 590;
		stu1.sgrade = 'A';
		stu1.sroll = "1361D5716";
		stu1.printData();*/
		//stu1.studentdata(500, "Faymuddin", 'A', "09RT1A0411");
		//stu1.printData();
		
		//constructor
		Student stu = new Student(100, "Horse",'A', "09RT1A0411");
		stu.printData();

	}

}
