package com.example.Collections;

import java.util.TreeSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
//import java.util.LinkedHashSet;


public class SetCollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*LinkedHashSet<Integer> s= new LinkedHashSet<Integer>();
		s.add(100);
		s.add(89);
		s.add(3);
		s.add(4);
		s.add(null);
		s.add(3);
		System.out.println(s);*/
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int n=sc.nextInt();
		Set<Integer> s=new TreeSet<Integer>();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			s.add(arr[i]);
		}
		System.out.println(s);
	}

}
