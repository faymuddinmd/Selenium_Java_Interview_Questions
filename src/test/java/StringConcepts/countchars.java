package StringConcepts;

public class countchars {

	public static void main(String[] args) {
		String str = "Hero No one";
		char ch = 'o';
		int cnt=0;
		for(char c: str.toCharArray())
		{
			if(ch==c)
				cnt++;
			
		}
		System.out.println(cnt);

	}

}
