package NormalPrograms;

import java.util.Arrays;
import java.util.Collections;

public class SortingArrays {

	public static void main(String[] args) {
		Integer a[]= {9,4,1,8,0,5};
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println(Arrays.toString(a));
		

	}

}
