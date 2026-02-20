package StringConcepts;

public class PrintWordContainING {

	public static void main(String[] args) {
		String str = "Packing Working math scince gaining";
		String a[] = str.split(" ");
		for(String word : a)
		{ 
			if(word.toLowerCase().contains("ing"))
			{
				System.out.println(word);
			}
			
		}

	}

}
