package com.datastructures.circularLL;


class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
public class CircularLL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Node first=new Node(10);
		Node second=new Node(20);
		Node third=new Node(30);
		Node fourth=new Node(40);
		first.next=second;
		second.next=third;
		third.next=fourth;
		fourth.next=first;
		
		Node temp=first;
		do {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}while(temp!=first);
		
	}

}
