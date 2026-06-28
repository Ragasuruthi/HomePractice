package com.example.Linearsearch;

import java.util.Scanner;

public class stringsearch {
	public static int stringlinear(String s,char target) {
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==target) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		char target = sc.next().charAt(0);
		int index=stringlinear(s,target);
		System.out.println(index);

	}

}
