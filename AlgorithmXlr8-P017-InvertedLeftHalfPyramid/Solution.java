import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print n rows, row i (1-indexed) containing (n - i + 1) stars, right
        // aligned within a total width of n.

        for(int i=1;i<=n;i++){
            for(int k=1;k<=i-1;k++){
                System.out.print(" ");
            }
            for(int j=n-i+1;j>=1;j--){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
