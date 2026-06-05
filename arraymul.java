package javatrain;

import java.util.Scanner;

public class arraymul {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int mul=1;
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			mul*=arr[i];
		}
		System.out.print(mul);

	}

}
