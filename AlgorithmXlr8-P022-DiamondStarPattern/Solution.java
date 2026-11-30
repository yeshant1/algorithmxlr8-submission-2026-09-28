import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print a solid diamond of (2*n - 1) rows. Row r is (n - m) leading spaces
        // followed by (2*m - 1) stars, where m is that row's distance from the
        // nearer of the two tips (top or bottom).

        for(int i=1;i <= n;i++){
           for(int space=1;space<=n-i;space++){
            System.out.print(" ");
           }
           for(int star = 1;star <= 2*i-1;star++){
            System.out.print("*");
           }
           System.out.println();
        }

        for(int i = n-1;i>=1;i--){
            for(int space=1;space<=n-i;space++){
                System.out.print(" ");
            }
            for(int star = 1;star<=2 * i-1;star++){
                System.out.print("*");            
            }
            System.out.println();
        }
        
    }
}
