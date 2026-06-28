package com.datastructures.linkedlist;
class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
public class Linked {

	public static void main(String[] args) {
		
		//assigning values to list
		Node first=new Node(10);
		Node second=new Node(20);
		Node third=new Node(30);
		Node fourth=new Node(40);
		
		//creating link to each nodes
		first.next=second;
		second.next=third;
		third.next=fourth;
		
		//display the list elements
		Node temp=first;
		while(temp!=null) {
			System.out.print(temp.data+"--->");
			temp=temp.next;
		}
		System.out.println("null");
	}

}
