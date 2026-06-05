package javatrain;
import java.util.Scanner;

public class arrayrowsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter cols: ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        for(int i = 0; i < rows; i++) {
            int rowsum = 0;
            for(int j = 0; j < cols; j++) {
                rowsum += arr[i][j];
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(rowsum);
        }
    }
}
