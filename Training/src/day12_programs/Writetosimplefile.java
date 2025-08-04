package day12_programs;

import java.io.FileWriter;
import java.io.IOException;

public class Writetosimplefile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter writer = new FileWriter("C:/Users/abhas/OneDrive/Desktop/hello.txt");
			
			writer.write("My Name is Abhas\n");
			writer.write("This file is writing\n");
			
			writer.close();
			
			System.out.println("data written Successfully..");
		}
		catch(IOException e) {
			System.out.println("Error Occured while execution");
			e.printStackTrace();
		}

	}

}
