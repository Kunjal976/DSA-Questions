//O(n)
package ArrMedium;
public class MaximumSubArray3 {
    public static long OptimAL(int ar[]) {
        int n = ar.length;
        long mx = Long.MIN_VALUE;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += ar[i];
            if (sum > mx)
                mx = sum;

            if (sum < 0)
                sum = 0;
        }
        return mx;
    }
    public static void main(String[] args) {
        int ar[]={-1,1,2,-3,4,-2,0};
        System.out.println(OptimAL(ar));
    }
}
