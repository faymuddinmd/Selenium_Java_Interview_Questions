package StringConcepts;

public class StringReplace {

	public static void main(String[] args) {
		String str = "Mohammad named the meeting TP2 Interview Schedule Manual QA Mohammad";
		//String out = str.replace("Mohammad", "faymuddin");
		//System.out.println(out);
		
		String first = str.replaceFirst("Mohammad", "Faymuddin");
		System.out.println(first);

	}

}
