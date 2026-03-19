package ArrHard;

import java.util.*;

public class FourSum3 {
    public static List<List<Integer>> Optimal(int ar[], int target) {
        int n = ar.length;
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(ar);
        for (int i = 0; i < n; i++) {
            if (i > 0 && ar[i] == ar[i - 1])
                continue;

            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && ar[j] == ar[j - 1])
                    continue;
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) ar[i] + ar[j] + ar[left] + ar[right];
                    if (sum == target) {
                        ans.add(Arrays.asList(ar[i], ar[j], ar[left], ar[right]));
                        while (left < right && ar[left] == ar[left + 1])
                            left++;
                        while (left < right && ar[right] == ar[right - 1])
                            right--;

                        left++;
                        right--;
                    } else if (sum < target)
                        left++;
                    else right--;
                }
            }
        }
        return ans;    ///[1,1,1,2,2,3,3,3,4,5,5,6]
    }
    public static void main(String[] args) {
        int ar[] = {1,1,1,2,2,3,3,3,4,5,5,6};
        List<List<Integer>> res = Optimal(ar,8);
        System.out.println(res);
    }
}