package ArrMedium;

import java.util.Arrays;

public class TwoSum3 {
    public static String OptimisedSoution(int ar[], int target) {
        Arrays.sort(ar);
        int result[] = {-1, -1};
        int n = ar.length;
        int left = 0, right = n - 1;
        while (left < right) {
            int sum = ar[left] + ar[right];
            if (sum == target) {
                return "YES";
            } else if (target < sum) {
                right--;
            } else {
                left++;
            }
        }
        return "NO";
    }

    public static void main(String[] args) {
        int ar[] = {5, 1, 6, 9, 6, 0};
        System.out.println(OptimisedSoution(ar, 6));

    }
}
