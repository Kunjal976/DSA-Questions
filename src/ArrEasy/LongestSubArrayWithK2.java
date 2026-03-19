package ArrEasy;

//tc=O(n*n)
public class LongestSubArrayWithK2 {
    public static int findLongestSubarray(int ar[],long target) {
        int n=ar.length;
        int len=0;
        for(int i=0;i<n;i++){
            long sum=0;
            for (int j = i; j <n ; j++) {
                sum+=ar[i];
                if(sum==target)
                    len=Math.max(len,j-i+1);

            }
        } return len;
    }

    public static void main(String[] args) {
        int[] ar = {2,0,0,3};
        long k = 3;
        System.out.println(findLongestSubarray(ar,k));
    }
}
