import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print n rows, row i (1-indexed) containing (2*(n - i + 1) - 1) stars,
        // centered with (i - 1) leading spaces.

        for(int i=0;i<n;i++){
            for(int space_left=0;space_left<i;space_left++){
                System.out.print(" ");
            }
            for(int stars=0;stars<2*(n-i)-1;stars++){
                System.out.print("*");
            }
            System.out.println();
            
        }
    }
}
