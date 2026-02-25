package com.filehandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWrite {

	public static void main(String[] args) {
		
		try {
			FileWriter writer = new FileWriter("sample.txt");
			writer.write("Hello world");
			writer.close();
			
			FileReader reader = new FileReader("sample.txt");
			int ch;
			
			System.out.println("\nReading file content:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();
			
		} catch (IOException e) {
			System.out.println("Errot : "+e.getMessage());
		}
	}
}
