package com.example.InterfaceExample;

public class shapes {

	public static void main(String[] args) {
		square sq=new square(4.5);
		sq.calculateArea();
		
		sphere sp=new sphere();
		sp.calculateVolume();
		sp.calculateArea();
	}

}
