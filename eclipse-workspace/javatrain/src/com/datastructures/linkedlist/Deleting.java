package com.datastructures.linkedlist;
class Link extends LinkedList{
	
	void deleteAtBegg() {
		if(head==null) {
			System.out.print("empty list");
			return;
		}
		head=head.next;
	}
	
	void deleteAtEnd() {
		if(head==null) {
			System.out.print("empty list");
			return;
		}
		if(head.next==null) {
			head=null;
			return;
		}
		Node temp=head;
		while(temp.next.next!= null) {
			temp=temp.next;
		}
		temp.next=null;
	}
	
	
	void deletebypos(int pos) {
		if(head==null) {
			System.out.print("empty list");
			return;
		}
		if(pos==1) {
			deleteAtBegg();
			return;
		}
		Node temp=head;
		while(temp.next.next!= null) {
			temp=temp.next;
		}
		temp.next=temp.next.next;
	}
	
	
	void deleteByValue(int data) {

	    if (head == null) {
	        System.out.println("List is empty");
	        return;
	    }

	    if (head.data == data) {
	        deleteAtBegg();
	       
	        return;
	    }

	    Node temp = head;

	    while (temp.next != null && temp.next.data != data) {
	        temp = temp.next;
	    }

	    if (temp.next == null) {
	        System.out.println("Value not found");
	        return;
	    }

	    temp.next = temp.next.next;
	}
	
}
public class Deleting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Link mylist=new Link();
		mylist.insertatbegg(10);
		mylist.insertatbegg(20);
		mylist.insertatbegg(30);
		mylist.insertatbegg(40);
		mylist.display();
		mylist.deleteAtBegg();
		mylist.display();
		mylist.deleteAtEnd();
		mylist.display();
		mylist.deletebypos(1);
		mylist.display();
		mylist.deleteByValue(20);
		mylist.display();
	}

}
