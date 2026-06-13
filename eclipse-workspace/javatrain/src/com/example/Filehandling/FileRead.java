package com.example.Filehandling;

import java.io.*;
import java.nio.Buffer;

public class FileRead {

	public static void main(String[] args) throws IOException {
		// Reading a file char by char
		FileReader fr=new FileReader("handle.txt");
		int ch;
		while((ch=fr.read())!=-1) {
			System.out.print((char)ch);
		}
		fr.close();
	}

}
