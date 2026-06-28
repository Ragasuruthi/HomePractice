package com.example.BinarySearch;

import java.util.Scanner;

public class binary {
	public static int binary(int[] arr,int target) {
		int left=0;
		int right=arr.length-1;
		while(left<=right) {
			int mid=left+(right-left)/2;
			if(arr[mid] == target) {
				return mid;
			}
			if(arr[mid]>target) {
				right=mid-1;
			}
			else {
				left=mid+1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of elements in array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("enter the  elements of array:");
		// TODO Auto-generated method stub
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("enter the target in array:");
		int target=sc.nextInt();
		int result=binary(arr,target);
		if (result != -1) {
            System.out.println("Element found at index " + result);
        } else {
            System.out.println("Element not found");
        }
		
	}

}
