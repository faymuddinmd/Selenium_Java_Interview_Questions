package class_methods;

public class Greeting {
	
	// no parameters no return value
	 void m1()
	 {
		System.out.println("Hello ...."); 
	 }
	 
	 // no parameters but return value
	 String m2()
	 {
		 return("Hello How are you...?");
	 }
	 
	 void m3(String name)
	 {
		 System.out.println("Hello world" + name);
	 }
	 
	String m4(String country)
	 {
		 return("Hello"+ country);
	 }

}
