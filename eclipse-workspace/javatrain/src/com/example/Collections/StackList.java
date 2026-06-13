package com.example.Collections;
import java.util.Stack;

public class StackList{
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(10);   // Add element
        s.push(20);
        s.push(30);
        System.out.println(s);      // [10, 20, 30]
        System.out.println(s.peek()); // 30 (top element)
        System.out.println(s.pop());  // 30 (remove and return top)
        System.out.println(s);      // [10, 20]
        System.out.println(s.isEmpty()); // false
        System.out.println(s.size());    // 2
    }
}
