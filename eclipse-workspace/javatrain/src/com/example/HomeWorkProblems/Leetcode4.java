package com.example.HomeWorkProblems;

import java.util.Scanner;

public class Leetcode4{

    public int fib(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fib(n - 1) + fib(n - 2);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Leetcode4 obj = new Leetcode4 ();

        System.out.println("Fibonacci number is: " + obj.fib(n));

        sc.close();
    }
}