package practice;

public class remSpecialChar {

	public static void main(String[] args) {
		String str ="Hyderabad12!()@&#*";
		str =str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(str);

	}

}
