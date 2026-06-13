package javatrain;

import java.util.Arrays;

public class Student {
	String name;
	int rollno;
	int mark[]=new int[5];
	//methods
	int calculateTotal() {
		int total=0;
		for(int i=0;i<mark.length;i++) {
			total+=mark[i];
		}
		return total;
	}
	void display() {
		System.out.println("name:"+name);
		System.out.println("rollno:"+rollno);
		System.out.println(Arrays.toString(mark));
	}
}
