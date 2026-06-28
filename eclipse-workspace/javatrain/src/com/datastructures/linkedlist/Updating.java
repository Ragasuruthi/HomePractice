package com.datastructures.linkedlist;

class update extends LinkedList{
	
	void updateAtPosition(int pos, int value) {
	    if (pos<1) {
	        System.out.println("Invalid Position");
	        return;
	    }

	    Node temp = head;

	    for (int i = 1; i < pos && temp != null; i++) {
	        temp = temp.next;
	    }

	    if (temp == null) {
	        System.out.println("Position out of range");
	        return;
	    }

	    temp.data = value;
	}
	
	
	void updateByValue(int oldValue, int newValue) {

	    Node temp = head;

	    while (temp != null) {

	        if (temp.data==oldValue) {
	            temp.data = newValue;
	            return;
	        }

	        temp=temp.next;
	    }

	    System.out.println("Value not found");
	}
	
	void search(int key) {

	    if (head==null) {
	        System.out.println("List is empty");
	        return;
	    }

	    Node temp = head;
	    int pos = 1;

	    while (temp!=null) {

	        if (temp.data==key) {
	            System.out.println(key+" found at position "+pos);
	            return;
	        }

	        temp=temp.next;
	        pos++;
	    }

	    System.out.println(key + " not found");
	}
}
public class Updating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		update up=new update();
		up.insertatend(20);
		up.insertatend(30);
		up.insertatend(40);
		up.insertatend(50);
		up.insertatend(60);
		up.display();
		up.updateAtPosition(2, 90);
		up.display();
		up.updateByValue(60, 120);
		up.display();
		up.search(40);
		up.display();
		

	}

}
