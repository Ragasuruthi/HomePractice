package com.datastructures.linkedlist;
class reverse extends LinkedList{
	void rev() {
	    Node prev = null;
	    Node curr = head;
	    Node next = null;
	    while (curr != null) {
	        next = curr.next;   
	        curr.next = prev;   
	        prev = curr;        
	        curr = next;        
	    }
	    head = prev;
	}
}
public class Reversing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		reverse r = new reverse();
		r.insertatend(10);
		r.insertatend(20);
		r.insertatend(30);
		r.insertatend(40);
		r.insertatend(50);
		r.display();
		r.rev();
		r.display();

	}

}
