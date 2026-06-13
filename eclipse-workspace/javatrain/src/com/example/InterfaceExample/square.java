package com.example.InterfaceExample;

public class square implements shape1 {
	double radius;
	
	public square (double r) {
		this.radius=r;
	}

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		double result=(radius*radius);
		System.out.println("surface area of sphere =" + result);
	}

}
