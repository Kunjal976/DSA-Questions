package ArrMedium;
import java.util.HashMap;
public class CountSubArrays2 {
    public static int subArraySum(int ar[],int k) {
        int n = ar.length;
        HashMap<Integer, Integer> prefixSumCount = new HashMap<>();
        //initialise prefix sum and count of subArrays
        int prefixSum = 0;
        int count = 0;
        prefixSumCount.put(0, 1);

        for (int i = 0; i < n; i++) {
            // add current element to prefixSum
            prefixSum += ar[i];


            int need = prefixSum - k;
            if (prefixSumCount.containsKey(need))
                count += prefixSumCount.get(need);
        }

        prefixSumCount.put(prefixSum, prefixSumCount.getOrDefault(prefixSum, 0) + 1);

    return count;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, -3, 1, 1, 1, 4, 2, -3};
        int k=6;
        System.out.println(subArraySum(arr,k));
    }
}
