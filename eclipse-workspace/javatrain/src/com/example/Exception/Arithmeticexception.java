package com.example.Exception;

import java.util.*;
public class Arithmeticexception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age<18) {
			throw new ArithmeticException("not eligible");
		}
		else {
			System.out.println("Eligible");
		}

	}

}
