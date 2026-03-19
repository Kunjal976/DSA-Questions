//tc=O(n )
//sc=O(n)
package ArrHard;
import java.util.*;

public class LargestSubArrwith0 {
    public static int solveBrute(int ar[]) {
        int maxo = 0;
        HashMap<Integer, Integer> sumIndexMap = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            sum += ar[i];

            if (sum == 0) {
                maxo = i + 1;
            }
            //if sum is already present then check last index where
            //sum was that minus currebt position
            else if (sumIndexMap.containsKey(sum)) {
                maxo = Math.max(maxo, i - sumIndexMap.get(sum));
            }
            // first time seeing sum then store it
            else {
                sumIndexMap.put(sum, i);
            }
        }
        return maxo;
    }

    public static void main(String[] args) {

        int[] a = new int[]{9, -3, 3, -1, 6, -5};

        int ans = solveBrute(a);
        // print result
        System.out.println(ans);
    }
}