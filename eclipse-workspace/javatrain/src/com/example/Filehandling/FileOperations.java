package com.example.Filehandling;

import java.io.File;
import java.io.IOException;

public class FileOperations {

	public static void main(String[] args) throws IOException {
		File f=new File("handle.txt");
		if(!f.exists()) {
			if(f.createNewFile()) {
				System.out.println("file created");
			}
			else {
				System.out.println("file not created");
			}
		}
		else {
			System.out.println("file already exists");
			f.delete();
		}
		System.out.println(f.getName());
		System.out.println(f.getAbsoluteFile());

	}

}
