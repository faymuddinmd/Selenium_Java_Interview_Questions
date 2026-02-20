package java_practice;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) throws IOException {
		FileWriter fw= new FileWriter("C:\\Users\\Mohammad\\OneDrive\\Desktop\\json\\Text123.txt");
		BufferedWriter br = new BufferedWriter(fw);
		br.write("Fayera");
		br.close();
		System.out.println("Finished");

	}

}
