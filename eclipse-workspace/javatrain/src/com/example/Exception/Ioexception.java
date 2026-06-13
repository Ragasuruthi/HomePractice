package com.example.Exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Ioexception {

	public static void main(String[] args) throws FileNotFoundException{
		File f=new File("C:\\Users\\Raga Suruthi R\\eclipse-workspace\\javatrain\\src\\com\\example\\Exception\\Student");
		System.out.println("File Opened");

	}

}
