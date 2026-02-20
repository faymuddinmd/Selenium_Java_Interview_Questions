package StringConcepts;

public class RemoveSpecialCharactersString {

	public static void main(String[] args) {
		String str ="hello! workd@###### king&Queen";
		String rev = str.replaceAll("[^A-Za-z0-9]", "");
		System.out.println(rev);

	}

}
