package java_practice;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class GenerateRandomNoAndString {

	public static void main(String[] args) {
		//Approach 1
		Random rand = new Random();
		int randNum=rand.nextInt(100);
		System.out.println(randNum);
		
		//Approach 2
		System.out.println(Math.random());
		// print random numeric numbers
		String num =RandomStringUtils.randomNumeric(5);
		System.out.println(num);
		// print random string chars
		String str =RandomStringUtils.randomAlphabetic(10);
		System.out.println(str);
		

	}

}
