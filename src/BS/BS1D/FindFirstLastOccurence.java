//tc=O(n)
//sc=O(1)   as result is stored and returned and
// also the capacity of result is 2 which is const
package BS.BS1D;
public class FindFirstLastOccurence {
    public static int[] searchRange(int[] ar, int target) {
        int[] result = {-1, -1};

        for (int i = 0; i < ar.length; i++) {
            if (ar[i] == target) {
                if (result[0] == -1) {
                    result[0] = i;   // first occurrence
                }
                result[1] = i;       // last occurrence
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int ar[]={2,3,3,4,5,7,8};
        int ans[]=searchRange(ar,3);
        System.out.println( ans[0]+" "+ans[1]);
    }
}
