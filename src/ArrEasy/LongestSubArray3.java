package ArrEasy;

public class LongestSubArray3 {
    public static int findAnswer(int ar[],long k) {
        int n = ar.length;
       int left=0;
       int right=0;
       int sum=ar[0];
       int maxLen=0;
       while(right<n){  //2 3 5 1 9   k=10
          // sum > k  reduce left

            while(left<=right && sum > k){
                sum= sum-ar[left];
                left++;
            }
            // sum==k update the maxLen
           if(sum==k){
               maxLen=Math.max(maxLen,right-left+1);
           }
           right++;
           if(right < n)
               sum+=ar[right];
       }
       return maxLen;
    }
     public static void main(String[] args) {
        int[] a = {2, 3, 5, 1, 9,2,2,5,1};
        long k = 10;
        int len = findAnswer(a, k);
        System.out.println("The length of the longest subarray is: " + len);
    }

}
