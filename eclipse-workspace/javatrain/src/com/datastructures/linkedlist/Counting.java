package com.datastructures.linkedlist;

class count extends LinkedList{
	void countNodes() {
	    int count = 0;
	    Node temp = head;

	    while (temp != null) {
	        count++;
	        temp = temp.next;
	    }

	    System.out.println("Number of nodes: " + count);
	}
}
public class Counting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		count c=new count();
		c.insertatend(10);
		c.insertatend(20);
		c.insertatend(30);
		c.insertatend(40);
		c.countNodes();
	}
}
