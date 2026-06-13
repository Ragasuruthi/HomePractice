package com.example.Exception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ThrowsException {
	static void m1() throws FileNotFoundException{
		FileReader f=new FileReader("name");
		System.out.print("file opened");
	}
	public static void main(String[] args) {
		try {
			m1();
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
			e.printStackTrace();
		}

	}

}
