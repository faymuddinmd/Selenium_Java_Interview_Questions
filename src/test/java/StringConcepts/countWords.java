package StringConcepts;

public class countWords {

	public static void main(String[] args) {
		String str = "Home alone Home is only one Home";
		int cnt =0;
		String str1[] = str.split("\\s+");
		for(String ch : str1)
		{
			//System.out.println(ch);
			cnt++;
		}
		System.out.println(cnt);

	}

}
