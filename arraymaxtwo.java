package javatrain;

import java.util.Scanner;

public class arraymaxtwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int max=arr[0];
		int max2=arr[0];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]>max) {
				max=arr[i];
				break;
			}
			for(int j=0;j<n;j++) {
				if(arr[j]>max) {
					max2=arr[j];
				}
			}
			System.out.print(max2);
		}

	}

}
