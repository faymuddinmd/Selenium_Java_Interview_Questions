package StringConcepts;

public class word_startwith_W {

	public static void main(String[] args) {
		
			String str ="Hello java Hello world world is green";
			String a[]=str.split("\\s+");
			
			for(String ch : a)
			{
				if(ch.startsWith("H")||ch.startsWith("w"))
				{
					System.out.println(ch);
				}
			}
		

	}

}
