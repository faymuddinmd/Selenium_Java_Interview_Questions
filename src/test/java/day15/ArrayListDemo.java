package day15;

import java.util.ArrayList;

/* 1) Heterogenious data -- allowed
 * 2) Duplicate Elements -- allowed
 * 3) Multiple nulls -- allowed
 * 4) Insertion order -- preserved (Index)
 */

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//declaration
		ArrayList mylist = new ArrayList();
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("World");
		System.out.println(mylist.size());
		System.out.println(mylist);
		mylist.remove(1);
		System.out.println(mylist);
		mylist.add(0,"java");
		System.out.println(mylist);
		System.out.println(mylist.get(1));
		// read the data from arraylist
		for(Object x : mylist)
		{
			System.out.println(x);
		}
		
	}

}
