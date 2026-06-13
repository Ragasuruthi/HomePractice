package com.example.HomeWorkProblems;

import java.util.Scanner;

public class Leetcode2 {

    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int org = x;
        int rev = 0;
        while (x != 0) {
            int n = x % 10;
            rev = rev * 10 + n;
            x /= 10;
        }
        return org == rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int x = sc.nextInt();
        Leetcode2 obj = new Leetcode2();

        if (obj.isPalindrome(x)) {
            System.out.println(x + " is a Palindrome");
        } else {
            System.out.println(x + " is not a Palindrome");
        }

        sc.close();
    }
}
