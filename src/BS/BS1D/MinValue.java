package BS.BS1D;
//O(n)
public class MinValue {
    public static int Brute(int ar[]) {
        int minval = Integer.MAX_VALUE;
        for (int i : ar) {
            minval = Math.min(minval, i);
        }
        return minval;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int result = Brute(nums);
        System.out.println(result);
    }
}
