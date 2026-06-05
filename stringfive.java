package javatrain;
import java.util.*;
public class stringfive {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.next();
		String b=sc.next();
		char[] x = a.toLowerCase().toCharArray();
		char[] y = b.toLowerCase().toCharArray();
		Arrays.sort(x);
		Arrays.sort(y);
		if(Arrays.equals(x, y)) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not Anagram");
		}
		        
	}

}
