package com.datastructures.doublylinkedlist;
class update extends Insert{
	void updateByPos(int pos, int data) {
	    if (head == null) {
	        System.out.println("List Empty");
	        return;
	    }

	    if (pos < 1) {
	        System.out.println("Invalid Position");
	        return;
	    }

	    Node temp = head;
	    for (int i = 1; i < pos; i++) {
	        temp = temp.next;
	        if (temp == head) {
	            System.out.println("Position Out Of Range");
	            return;
	        }
	    }
	    temp.data = data;
	}
}
public class DLLUpdating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
