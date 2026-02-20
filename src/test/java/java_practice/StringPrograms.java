package java_practice;

public class StringPrograms {

	public static void main(String[] args) {

		String s1="Selenium Java";
		String s2="Hello world";
		String s3="Pen and Pencil";
		System.out.println(s1.length());
		System.out.println(s1.concat(s2));// concat will join result
		System.out.println(s1.concat(s2).concat(s3));
		//trim() - will remove right and left spaces from string
		s1="     automation      ";
		System.out.println(s1.trim());
		//charAt()- returns a single char based on Index we passed
		// index will count from zero
		
		s1="Most powerful";
		System.out.println(s1.charAt(0));
		
		// contains()- returns boolean values (true/false)
		s1="welcome";
		System.out.println(s1.contains("wel"));
		
		// equals() & equalsIgnoreCase() - both returns boolean values
		s1="MADAM";
		s2="madam";
		System.out.println(s1.equals(s2));// false
		System.out.println(s1.equalsIgnoreCase(s2));//true because it will ignore Alphabetical cases
		
		// replace()-replace single or multiple char in a string
		s1 = "Hello welcome to the string world and say Hello";
		String s=s1.replace('l','p'); // replace with l-->p
		System.out.println(s);
	    System.out.println(s1.replace("Hello", "Bye")); // replace with Hello--> Java
	    
	    // substring()- to extract substring from main string
	    s1="HouseHold";
	    System.out.println(s1.substring(0,5));
	    
	    s1 ="Hai";
	    s2="Hello";
	    s3="World";
	    System.out.println(s1.concat(s2).concat(s3));
	    
	    //split()- should not use * $ ^ ? . + -
	    s1 = "Testing,Automation,Selenium";
	    String a[]=s1.split(",");
	    for(int i=0;i<a.length;i++)
	    {
	      System.out.println(a[i]);	
	    }
	    
	    // toUpperCase(), toLowerCase()
	    s1="HOW ARE YOU";
	    String s9=s1.toLowerCase();
	    System.out.println(s9);
	    


	}

}
