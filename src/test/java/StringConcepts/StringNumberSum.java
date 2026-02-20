package StringConcepts;

public class StringNumberSum {

	public static void main(String[] args) {
		String str = "Automation 123testing";
		String a[]=str.split("\\s+");
		StringBuffer letter = new StringBuffer();
		int sum=0;
		String partone=a[0];
		String parttwo=a[1].toLowerCase();
		for(char ch : parttwo.toCharArray())
		{
			if(Character.isDigit(ch))
			{
				sum = sum+ch-'0';
			}
			else
			{
				letter.append(ch);
			}
		}
		System.out.println(partone+" "+sum+letter);

	}

}
