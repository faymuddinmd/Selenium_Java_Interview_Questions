package day15;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		hm.put(100, "Testing");
		hm.put(101, "Faymuddin");
		hm.put(102, "Sahera");
		hm.put(101, "Fayera#@0");
		System.out.println(hm.size());
		//hm.remove(101);
		System.out.println(hm);

	}

}
