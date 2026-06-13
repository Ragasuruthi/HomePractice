package com.example.Collections;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicate {

    public static void main(String[] args) {

        Set<Integer> s = new TreeSet<>();
        int[] arr = {1,1,2,2,2,3,3,4,5,6,6,7,8,8};

        for (int i = 0; i < arr.length; i++) {
            s.add(arr[i]);
        }
        System.out.println("Without Duplicates: " + s);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        Set<Integer> set = new TreeSet<>();
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }
        System.out.println("Without Duplicates: " + set);
    }
}
