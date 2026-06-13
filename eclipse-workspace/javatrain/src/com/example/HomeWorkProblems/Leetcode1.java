package com.example.HomeWorkProblems;

import java.util.*;
class Leetcode1 {
    public List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Leetcode1 obj = new Leetcode1();
        List<String> result = obj.fizzBuzz(15);
        System.out.println(result);
    }
}