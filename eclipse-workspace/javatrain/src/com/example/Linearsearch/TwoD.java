package com.example.Linearsearch;

import java.util.Arrays;
import java.util.Scanner;

public class TwoD {
	public static int[] linear(int arr[][] ,int target) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				if(arr[i][j]==target) {
					return new int[] {i,j};
				}
			}
		}
		
		return new int[] {-1,-1};
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int[][] arr=new int [r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		int target=sc.nextInt();
		int[] result=linear(arr,target);
		System.out.println(Arrays.toString(result));

	}


}
