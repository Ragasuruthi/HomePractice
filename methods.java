package javatrain;
import java.util.*;

public class methods {
	static void display() {
		int a=10;
		int b=20;
		System.out.println(a+b);
	}
	static void display(int a,int b) {
		System.out.println(a+b);
	}
	static int dis(int a,int b) {
		return a+b;
	}
	static void cal() {
		String str="mala";
		System.out.print(str);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		display();
		display(20,40);
		System.out.println(dis(30,60));
		cal();
	}

}
