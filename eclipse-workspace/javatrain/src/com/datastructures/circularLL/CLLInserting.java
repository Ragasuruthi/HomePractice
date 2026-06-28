package com.datastructures.circularLL;

/*class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}*/

class inserting extends CircularLL {

    Node head;

    void insertAtBeginning(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        newNode.next = head;
        temp.next = newNode;
        head = newNode;
    }

    void deleteAtBeginning() {

        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = head.next;
        head = head.next;
    }
    
    void deleteAtEnd() {

        // Empty list
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        // Only one node
        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        // Move to second-last node
        while (temp.next.next != head) {
            temp = temp.next;
        }

        temp.next = head;
    }
    
    void display() {

        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + "--->");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(head)");
    }
}

public class CLLInserting {

    public static void main(String[] args) {

        inserting list = new inserting();

        list.insertAtBeginning(10);
        list.insertAtBeginning(20);
        list.insertAtBeginning(30);
        list.insertAtBeginning(40);

        System.out.println("Before Deletion:");
        list.display();

        list.deleteAtBeginning();

        System.out.println("After Deletion:");
        list.display();
        
        list.deleteAtEnd();
        list.display();
    }
}