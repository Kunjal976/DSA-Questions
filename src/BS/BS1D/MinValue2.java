package BS.BS1D;
// for rotated Subarray only
public class MinValue2 {
    public static int Optimal(int ar[]) {
        int low = 0, high = ar.length - 1;
        while (low < high) {
            int mid = (low + high) / 2;
            if (ar[mid] > ar[high])
                low = mid + 1;
            else
                high = mid;
        }
        return ar[low];
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int result = Optimal(nums);
        System.out.println( result);
    }
}
