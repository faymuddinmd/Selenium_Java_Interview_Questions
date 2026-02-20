package StringConcepts;

public class reverseWords {

	public static void main(String[] args) {


		String str ="hello world keep going on";
		int j = str.length()-1;
		char ch[] = str.toCharArray();
		int i=0;
		char temp;
		while(i<j)
		{
			temp=ch[i];
			ch[i]=ch[j];
			ch[j]=temp;
			i++;
			j--;
		}
		String rev = new String(ch);
		System.out.println(rev);

	}

}
