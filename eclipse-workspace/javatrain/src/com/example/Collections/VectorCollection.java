package com.example.Collections;

import java.util.Enumeration;
import java.util.Vector;

public class VectorCollection {
	public static void main(String[] args) {
		Vector<Integer> v = new Vector<Integer>();
		v.addElement(1);
		v.addElement(2);
		v.addElement(4);
		v.addElement(6);
		v.addElement(7);
		
		//to iterate it enumeration class is there
		Enumeration<Integer> e = v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
	}
}
