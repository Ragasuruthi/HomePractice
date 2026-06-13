package com.example.Filehandling;
import java.io.*;

public class Filewrite {

	public static void main(String[] args) throws IOException {
		FileWriter write= new FileWriter("C:\\Users\\Raga Suruthi R\\eclipse-workspace\\javatrain\\handle.txt",true);
		write.write("helloworld\n");
		write.write("first javaclass\n");
		write.write("first javaclass\n");
		write.close();
	}

}
