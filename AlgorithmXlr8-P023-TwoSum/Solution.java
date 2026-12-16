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

        
        Map<Long,Integer> m = new HashMap<>();
        for(int i=0;i<n;i++){
            long numberToFind = target - nums[i];
            if(m.containsKey(numberToFind)){
                System.out.println("["+m.get(numberToFind)+","+i+"]");
                return;
            }
            m.put(nums[i],i);
        }

        System.out.println("[-1,-1]");
        
    }
}
