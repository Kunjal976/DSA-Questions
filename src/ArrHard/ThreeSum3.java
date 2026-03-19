//tc=O(nlogn)+O(n*n)

package ArrHard;
import java.util.*;
public class ThreeSum3 {
    public static List<List<Integer>> Optimal(int ar[]){
        Arrays.sort(ar);
        int n= ar.length;
        List<List<Integer>> ans =new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            if (i > 0 && ar[i] == ar[i - 1]) {
                continue;
            }
            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = ar[i] + ar[left] + ar[right];
                if (sum == 0) {
                    ans.add(Arrays.asList(ar[i], ar[left], ar[right]));
                    left++;
                    right--;
                    while (left < right && ar[left] == ar[left - 1])
                        left++;
                    while (left < right && ar[right] == ar[right + 1])
                        right--;
                } else if (sum < 0)
                    left++;
                else right--;
            }
        }
            return ans;
    }

    public static void main(String[] args) {
        int ar[]={-1, 0, 1, 2, -1, -4};   //-4,-1,-1,0,1,2
        List<List<Integer>> result=Optimal(ar);
        System.out.println(result);

    }
}
