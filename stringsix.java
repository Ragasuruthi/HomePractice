package javatrain;
import java.util.*;
public class stringsix {
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
        String str = sc.next();
        String rev = "";
        for (int i=str.length()-1;i>= 0;i--) {
            rev=rev+str.charAt(i);
        }
        if(str.equals(rev)) {
        	System.out.print("palindrome");
        }
        else {
        	System.out.print("not palindrome");
        }
    }
}
