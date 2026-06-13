package com.example.Polymorphism;

public class Dog extends Animal{
	String name="Animal";
	Dog(){
		super();
		System.out.println("inside the dog constructor");
	}
	void sound() {
		super.sound();
		System.out.println("Dog barking");
	}

}
