package execisepoblems;

import java.util.*;

public class leaderArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int index=0;
		
		for(int i=0;i<arr.length;i++) {
			if(!(arr[i]==0)) {
				arr[index]=arr[i];
				index++;
			}
		}
		while(index<n) {
			 arr[index] = 0;
	         index++;
		}
		System.out.print(Arrays.toString(arr));

	}

}
