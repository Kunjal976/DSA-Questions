//O(n*n*n)
package ArrMedium;
public class MaximumSubArray {
    public static int  findSubArray(int  ar[]){
        int n=ar.length;
        int maximum=Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                int sum=0;
                for (int k = i; k <=j ; k++) {
                     sum+=ar[k];
                }
                maximum=Math.max(maximum,sum);
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        int ar[]={-1,1,2,-3,4,-2,0};
        System.out.println(findSubArray(ar));
    }
}
