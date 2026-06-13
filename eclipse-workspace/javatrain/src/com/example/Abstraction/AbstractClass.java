package com.example.Abstraction;

public abstract class AbstractClass {

    AbstractClass() {
        System.out.println("inside the class of abstract");
    }

    void print() {
        System.out.println("inside display method");
    }

    public abstract void display();

    public final void show() {
        System.out.println("inside show method");
    }

    public static void main(String[] args) {

        Childclass ab = new Childclass();

        ab.print();
        ab.display();
        ab.show();
    }
}