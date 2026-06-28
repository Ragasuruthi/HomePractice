package com.datastructures.linkedlist;
class LinkedList{
	Node head;
	
	//inserting the element in the beginning
	void insertatbegg(int data){
		Node newnode=new Node(data);
		newnode.next=head;
		head=newnode;
	}
	
	//inserting the element at the end
	void insertatend(int data){
		if(head==null) {
			insertatbegg(data);
			return;
		}
		Node newnode=new Node(data);
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newnode;
	}
	
	//inserting the element by position and value
	void insertatpos(int pos,int data) {
		if(pos<1) {
			System.out.println("Invalid position");
			return;
		}
		if(pos==1) {
			insertatbegg(data);
			return;
		}
		Node newnode=new Node(data);
		Node temp=head;
		for(int i=1;i<pos-1 && temp!=null;i++) {
			temp=temp.next;
		}
		if(temp==null) {
			System.out.println("position out of range");
			return;
		}
		newnode.next=temp.next;
		temp.next=newnode;
	}
	
	
	void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println("null");
	}
}
public class Inserting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList list=new LinkedList();
		list.insertatbegg(10);
		list.insertatbegg(20);
		list.insertatbegg(30);
		list.insertatbegg(40);
		list.display();
		list.insertatend(50);
		list.display();
		list.insertatpos(0, 60);
		list.display();
		list.insertatpos(1, 70);
		list.display();
		list.insertatpos(2, 80);
		list.display();
		list.insertatpos(3, 90);
		list.display();
		list.insertatpos(4, 100);
		list.display();
	}

}
