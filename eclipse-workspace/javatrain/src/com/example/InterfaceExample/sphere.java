package com.example.InterfaceExample;

public class sphere implements shape1,shape2 {
	double radius=5.6;

	@Override
	public void calculateVolume() {
		// TODO Auto-generated method stub
		double result=(4/3)*pi*radius*radius*radius;
		System.out.println("volume of sphere = "+result);
	}

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		double result=(4*pi*radius*radius);
		System.out.println("surface area of sphere =" + result);
	}
}
