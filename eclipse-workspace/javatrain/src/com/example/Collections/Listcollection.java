package com.example.Collections;

import java.util.*;

public class Listcollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list= new ArrayList<String>();
		list.add("World");
		list.add(1,"java");
		list.add("java");
		list.add("people");
		list.add(null);
		System.out.println(list);
		//for loop
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i)+" ");
		}
		System.out.println();
		//for each 
		/*for(String s : List ) {
			System.out.println();
		}*/
		System.out.println("iterator"); //only forward 0 to n
		Iterator<String> itr=list.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("Listiterator"); //only forward and backward 0 to n
		ListIterator<String> litr=list.listIterator();
		//backward hasPrevious();
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		
	}

}
