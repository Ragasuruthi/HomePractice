package com.datastructures.doublylinkedlist;

class Insert{
	Node head;
	
	void DLLinsertatbegg(int data){
		Node newnode=new Node(data);
		
		if (head == null) {
            head = newnode;
            return;
        }
		
		newnode.next=head;
		head.prev=newnode;
		head=newnode;
	}
	
	void DLLinsertatend(int data) {
	    Node newNode = new Node(data);
	    if (head == null) {
	        head = newNode;
	        return;
	    }

	    Node temp = head;
	    
	    while (temp.next != null) {
	        temp = temp.next;
	    }

	    temp.next = newNode;
	    newNode.prev = temp;
	}
	
	void DLLinsertatpos(int pos,int data) {
		if(head==null) {
			System.out.print("List is empty");
		}
		
		if(pos==1) {
			DLLinsertatbegg(data);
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
		newnode.prev =temp;
		if(temp.next!=null) {
			temp.next.prev = newnode;
		}
		temp.next=newnode;
	}
	
	void displayBack() {
		Node temp=head;
		while(temp.next != null) {
	        temp = temp.next;
        }

	    while(temp != null) {
	        System.out.print(temp.data + "--->");
	        temp = temp.prev;
	    }

	    System.out.println("null");
	}
	
	void displayForward() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"--->");
			temp=temp.next;
		}
		System.out.println("null");
	}
}
public class DLLInserting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Insert i=new Insert();
		i.DLLinsertatend(10);
		i.DLLinsertatend(20);
		i.DLLinsertatend(30);
		i.DLLinsertatend(40);
		i.DLLinsertatend(50);
		i.displayForward();
		i.displayBack();
		i.DLLinsertatpos(3,60);
		i.displayForward();

	}

}
