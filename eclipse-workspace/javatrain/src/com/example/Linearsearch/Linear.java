package com.example.Linearsearch;

import java.util.Scanner;

public class Linear {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("enter the target element: ");
		int target=sc.nextInt();
		for(int i=0;i<n;i++) {
			if(arr[i]==target) {
				System.out.println(arr[i] +"element found at index"+ i);
				return;
			}
		}
	}

}
