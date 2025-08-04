package day12_programs;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriter_1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedWriter bff= new BufferedWriter(new FileWriter("C:/Users/abhas/OneDrive/Desktop/hello.txt")); 
		{
			bff.write("this is buffered Writer Writing");
			bff.close();
			System.out.println("File written Successfully..");
			
		}
		

	}

}
