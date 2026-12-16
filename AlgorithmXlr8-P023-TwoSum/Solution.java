import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long target = sc.nextLong();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();

        // Write your solution here.
        // Print the two indices (space-separated) whose values sum to target.

        
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j] ==target){
                   System.out.println("["+i+","+j+"]");
                   return;
                }

            }
            
        }
        System.out.println("[-1,-1]");
        
    }
}
