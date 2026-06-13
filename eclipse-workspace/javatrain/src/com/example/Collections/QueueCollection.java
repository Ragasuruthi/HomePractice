package com.example.Collections;

import java.util.*;

public class QueueCollection {

	public static void main(String[] args) {
		Queue<String> q=new LinkedList<String>();
		q.add("A");
		q.add("B");
		q.add("C");
		q.add(null);
		System.out.println(q);
		
		PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
		//pq.
		Map<String,Integer> m = new HashMap<String,Integer>();
		m.put("vishal",101);
		m.put("sachin",102);
		m.put("vaibhav",103);
		m.put("Arun",104);
		m.put("vishnu",105);
		m.put(null,106);
		System.out.println("HashMap m1"+m);
		m.put("vaibhav", 109);
		m.put(null,108);
		System.out.println("HashMap m1"+m);
		Iterator<String> itk=m.keySet().iterator();
		while(itk.hasNext()) {
			System.out.println(" "+itk.next());
		}
		Iterator<Integer> itk1=m.values().iterator();
		while(itk1.hasNext()) {
			System.out.println(" "+itk1.next());
		}
		
		Set<String> s=m.keySet();
		System.out.println("KeySet "+s);
		//Collection<Integer> c=m.Collection();
		
		Iterator<String> itr=m.keySet().iterator();
		while(itr.hasNext()) {
			String Key=itr.next();
			System.out.println("key : "+m.get(Key));
		}
		
	}

}
