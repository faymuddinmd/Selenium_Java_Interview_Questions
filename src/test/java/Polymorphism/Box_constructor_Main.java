package Polymorphism;

public class Box_constructor_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Box_constructor b = new Box_constructor();
		System.out.println(b.volume());
		Box_constructor b1 = new Box_constructor(10.5,12.5,17.0);
		System.out.println(b1.volume());
		Box_constructor b2 = new Box_constructor(10.5);
		System.out.println(b2.volume());

		

	}

}
