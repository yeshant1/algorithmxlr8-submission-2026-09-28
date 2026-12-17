import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        // Write your solution here.
        // Print s reversed.
        char[] word = s.toCharArray();
        int l = 0;
        int r = word.length - 1;
        while(l<r){
            char temp = word[l];
            word[l] = word[r];
            word[r] = temp;

            l++;
            r--;
        }

        String reversed = new String(word);
        System.out.println(reversed);
    }
}
