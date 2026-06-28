package com.datastructures.doublylinkedlist;

class delete extends Insert {
	
	void DLLdeleteatbegg() {
		if(head==null) {
			return;
		}
		if(head.next==null) {
			head=null;
			return;
		}
		head=head.next;
		head.prev=null;
	}
	
	void DLLdeleteatend() {
		if(head==null) {
			return;
		}
		if(head.next==null) {
			head=null;
			return;
		}
		Node temp=head;
		while(temp.next!=null){
			temp=temp.next;
		}
		temp.prev.next=null;
	}
	
	void DLLdeleteByPos(int pos) {

	    if (head==null) {
	        System.out.println("List Empty");
	        return;
	    }

	    if (pos<1) {
	        System.out.println("Invalid Position");
	        return;
	    }

	    if (pos==1) {
	    	DLLdeleteatbegg();
	        return;
	    }

	    Node temp = head;

	    for (int i=1;i<pos-1 && temp.next!=head;i++) {
	        temp = temp.next;
	    }

	    if (temp.next == head) {
	        System.out.println("Position Out Of Range");
	        return;
	    }

	    temp.next = temp.next.next;
	}
	
	void deleteByValue(int value) {

	    if (head == null) {
	        System.out.println("List Empty");
	        return;
	    }

	    if (head.data == value) {
	        DLLdeleteatbegg();
	        return;
	    }

	    Node temp = head;

	    while (temp.next != head && temp.next.data != value) {
	        temp = temp.next;
	    }

	    if (temp.next == head) {
	        System.out.println("Value Not Found");
	        return;
	    }

	    temp.next = temp.next.next;
	}
}
public class DLLDeleting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		delete d=new delete();
		d.DLLinsertatend(10);
		d.DLLinsertatend(20);
		d.DLLinsertatend(30);
		d.DLLinsertatend(40);
		d.DLLinsertatend(50);
		d.displayForward();
		d.DLLdeleteatbegg();
		d.displayForward();
		d.DLLdeleteatend();
		d.displayForward();
		d.DLLdeleteByPos(3);
		d.displayForward();

	}

}
