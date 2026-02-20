package day15;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		//declaration
		HashSet myset = new HashSet();
		myset.add("Testing");
		myset.add(100);
		myset.add(205.5);
		myset.add(null);
		myset.add("Automation");
		myset.add("QA");
		myset.add("Display");
		myset.add("Automation");
		myset.add(null);
		System.out.println(myset);
		myset.remove("Automation");
		System.out.println(myset);
		
		for(Object x : myset)
		{
			System.out.println(x);
		}

	}

}
