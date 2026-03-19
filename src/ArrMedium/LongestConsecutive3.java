//tc=O(n) +O(2n) =O(3n)
// 2*n instead of n*n because the set would be
//traversed at most twice
//sc=O(n)

package ArrMedium;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive3 {
    public static int Optimal(int ar[]) {
        int n = ar.length;
        if (n == 0)
            return 0;
        int longest = 1;
        Set<Integer> set = new HashSet<>();
        for (int i : ar) {
            set.add(i);
        }
        //finding consecutive numbers
        for (int s : set) {
            //if s is a starting number
            if (!set.contains(s - 1)) {
                int count = 1;
                int x = s;
                while (set.contains(x + 1)) {
                    x = x + 1;
                    count += 1;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }


    public static void main(String[] args) {
        int[] a = {100, 200, 1, 2, 3, 4};

        System.out.println(Optimal(a));
    }
}