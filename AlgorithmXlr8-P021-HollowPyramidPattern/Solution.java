import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print a centered, hollow pyramid: row i has (n - i) leading spaces and
        // a star region of width (2*i - 1), hollow except the very last row,
        // which is completely solid.

        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i -1;j++){
                if(j == 1 || j == 2*i -1){
                    System.out.print("*");
                }else if(i == n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}
