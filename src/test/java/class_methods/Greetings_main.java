package class_methods;

public class Greetings_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Greeting gr = new Greeting();
		gr.m1();
		String a =gr.m2();
		System.out.println(a);
		
		gr.m3("English");
		
		String b = gr.m4("India");
		System.out.println(b);

	}

}
