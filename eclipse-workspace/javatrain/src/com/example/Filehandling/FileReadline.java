package com.example.Filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReadline {
	public static void main(String[] args) throws IOException {
		 BufferedReader br= new BufferedReader(new FileReader("handle.txt"));
		 String line;
		 while((line=br.readLine())!=null) {
			 String[] word=line.split(" ");
			 for(String words:word) {
				 System.out.println(words);  
			 }
		}
		br.close();
	}

}
