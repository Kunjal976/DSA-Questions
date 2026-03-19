//tc=O(n+m)
//sc=O(1)
package ArrHard;
//merge two sorted arrays with no extra space
//array1 contains all extra space to fit arr2
public class MergeTwoArrays {
    public static void mergeBrute(int ar1[],int m,int n,int ar2[]) {
        int i = m - 1, j = n - 1,
                k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (ar1[i] > ar2[j]) {
                ar1[k] = ar1[i];
                i--;
                k--;
            } else {
                ar1[k] = ar2[j];
                k--;
                j--;
            }
        }
        while (j >= 0) {
            ar1[k] = ar2[j];
            k--;
            j--;
        }
    }
        public static void main(String args[]){
            int[] nums1 = {1, 3, 5, 0, 0, 0};
            int[] nums2 = {2, 4, 6};
            int m = 3, n = 3;
            mergeBrute(nums1,m,n,nums2);
            for(int i:nums1){
                System.out.print(i+" ");
            }
    }
}
