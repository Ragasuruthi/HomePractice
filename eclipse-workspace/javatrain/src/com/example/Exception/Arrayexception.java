package com.example.Exception;
public class Arrayexception {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=5;
		    int c=a/b;
		    System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println("my program is terminated because of ArithmeticException ");
		}
		try {
            int[] arr = {10,20,30,40,60};
            System.out.println(arr[9]);
        }
		catch(ArrayIndexOutOfBoundsException e1){
			System.out.println("my program is terminated because of Arrayindexoutofbound Exception ");
		}
		try {
			int[] arr1 = new int[-10];
        }
		catch(NegativeArraySizeException e2){
			System.out.println("my program is terminated because of NegativeArraySize Exception ");
		}
		finally {
			System.out.println("inside finally block");
		}
	}

}
