package com.example.Collections;

import java.util.*;
public class PriorityQueueClass {

	public static void main(String[] args) {
		Queue<Integer> pq = new PriorityQueue<>();
		

		pq.add(50);
		pq.add(10);
		pq.add(30);
		pq.add(20);
		//pq.add(null);
		//System.out.println("Min Heap");
		System.out.println(pq);
		System.out.println("Max Heap");
		PriorityQueue<Integer> pq1 =
        	    new PriorityQueue<>(Collections.reverseOrder());

        	pq1.add(10);
        	pq1.add(20);
        	pq1.add(50);
        	//System.out.println(pq1);
        	  System.out.println("Max Heap Array Layout: " + pq1); // Output: [50, 10, 20]
              
              System.out.print("Max Heap Sorted Poll: ");
              while (!pq1.isEmpty()) {
                  System.out.print(pq1.poll() + " "); // Output: 50 20 10
                  System.out.println(pq1);
              }
              System.out.println();
	}

}
