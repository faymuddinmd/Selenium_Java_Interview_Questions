package practice;

public class ExceptionHandle3 {

	public static void main(String[] args) {
		// TODO NumberFormatException
		String str="123abcd";
		int num = Integer.parseInt(str);
		System.out.println(num);

	}

}
