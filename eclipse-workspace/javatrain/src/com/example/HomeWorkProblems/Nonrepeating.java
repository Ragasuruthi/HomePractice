package com.example.HomeWorkProblems;

import java.util.*;

public class Nonrepeating {
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	
        String str = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        int n = str.length();
        for (int i = 0; i < n; i++) {
           char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                System.out.println(ch);
                return;
            }
        }

        System.out.println("_");
    }
}
