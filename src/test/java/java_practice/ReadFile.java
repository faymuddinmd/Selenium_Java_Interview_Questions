package java_practice;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) throws IOException {
		FileReader fr = new FileReader("C:\\Users\\Mohammad\\OneDrive\\Desktop\\json\\Text123.txt");
		BufferedReader br = new BufferedReader(fr);
		String str;
		
		while((str=br.readLine())!=null)
		{
			System.out.println(str);
		}
		br.close();
		System.out.println("finished");

	}

}
