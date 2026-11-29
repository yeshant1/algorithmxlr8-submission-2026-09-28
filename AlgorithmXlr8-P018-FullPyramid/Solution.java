import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print n rows, row i (1-indexed) containing (2*i - 1) stars, centered
        // with (n - i) leading spaces.

        for(int i= 0;i<n;i++){
            for(int space_left = i;space_left<n-1;space_left++){
                System.out.print(" ");
            }
            for(int stars = 1;stars<=2*i+1;stars++){
                System.out.print("*");
            }
            
            System.out.println();


        }
    }
}
