package practice;

import java.util.ArrayList;

public class DemoArrayList {

	public static void main(String[] args) {
    ArrayList mylist = new ArrayList();
    mylist.add(100);
    mylist.add(20.5);
    mylist.add("Welcome");
    mylist.add(null);
    mylist.add(100);
    System.out.println("old list: "+mylist);
    ArrayList mylist2= new ArrayList();
    mylist2.add("Welcome");
    mylist2.add(null);
    mylist.removeAll(mylist2);
    System.out.println("new list:"+mylist);

	}

}
