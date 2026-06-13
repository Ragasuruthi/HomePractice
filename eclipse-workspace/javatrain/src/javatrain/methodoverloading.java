package javatrain;

public class methodoverloading {
	static void add(int a,int b) {
		System.out.println(a+b);
	}
	static void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(4,5);
		add(5,6,7);
	}
}
