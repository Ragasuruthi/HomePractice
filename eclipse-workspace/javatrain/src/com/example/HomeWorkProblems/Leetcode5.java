package com.example.HomeWorkProblems;

import java.util.*;

public class Leetcode5 {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int pre = 1;
        int post = 1;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            result[i] *= pre;
            pre *= nums[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            result[i] *= post;
            post *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Leetcode5 obj = new Leetcode5();

        int[] result = obj.productExceptSelf(nums);

        System.out.println("Output Array:");
        System.out.println(Arrays.toString(result));

        sc.close();
    }
}
