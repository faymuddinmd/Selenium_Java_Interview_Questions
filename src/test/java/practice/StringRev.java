package practice;

public class StringRev {

	public static void main(String[] args) {
		String str = "ABCDEF";
		char ch[]=str.toCharArray();
		int i=0,j=str.length()-1;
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
