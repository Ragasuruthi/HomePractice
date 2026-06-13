package javatrain;
import java.util.*;

class Animal{
	int legs=4;
	
	public void eat() {
		System.out.println("animal is eating");
	}
	public void walk() {
		System.out.println("actively walking");
	}
}
class dog extends Animal{
	String Bark="Yes";
}
public class pillarinheritance {

	public static void main(String[] args) {
		dog sc=new dog();
		System.out.println(sc.Bark);
		sc.eat();
		sc.walk();
		// TODO Auto-generated method stub

	}

}
