package StringConcepts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class sample {

	public static void main(String[] args) 
	{
		String str ="Hello world my is faymuddin";
		char target = 'l';
		int cnt=0;
		for(char ch : str.toCharArray())
		{
			if(ch==target)
				cnt++;
		}
		System.out.println(cnt);
	}
}
