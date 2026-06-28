package com.datastructures.doublylinkedlist;


class Node{
	int data;
	Node prev;
	Node next;
	
	Node(int data){
		this.data=data;
		this.prev=null;
		this.next=null;
	}
}
public class DoublyLL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Node n1=new Node(10);
		Node n2=new Node(20);
		Node n3=new Node(30);
		Node n4=new Node(40);
		Node n5=new Node(50);
		
		n1.next=n2;
		n1.prev=null;
		n2.next=n3;
		n2.prev=n1;
		n3.next=n4;
		n3.prev=n2;
		n4.next=n5;
		n4.prev=n3;
		n5.next=null;
		n5.prev=n4;
		
		

	}

}
