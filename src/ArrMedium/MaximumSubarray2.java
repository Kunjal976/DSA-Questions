//O(n*n)
package ArrMedium;
public class MaximumSubarray2 {
    public static int BetterAproach(int ar[]){
        int maxi=Integer.MIN_VALUE;
        int n=ar.length;
        for(int i=0;i<n;i++){
            int sum=0;
            for (int j = i; j < n; j++) {
                sum+=ar[j];
                maxi=Math.max(sum,maxi);
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
        int ar[]={-1,1,2,-3,4,-2,0};
        System.out.println(BetterAproach(ar));
    }
}
