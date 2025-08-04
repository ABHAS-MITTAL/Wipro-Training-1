package day12_programs;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterProgram {

	public static void main(String[] args) throws IOException {
		String contenttowrite="HEllo I am writing in file";
		FileWriter writer1= new FileWriter("C:/Users/abhas/OneDrive/Desktop/hello.txt");
		writer1.write(contenttowrite);
		
		writer1.close();
		System.out.println("Contents Written Successfully");

	}

}
