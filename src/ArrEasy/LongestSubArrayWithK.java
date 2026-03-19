package ArrEasy;

// tc = ~O(n*n*n)
//sc=O(1)
public class LongestSubArrayWithK {
    public static int findLongestSubarray(int ar[],int target){
        int n=ar.length;
        int len=0;
        for(int i=0;i<n;i++){

            for(int j=i;j<n;j++){
                int sum=0;

                for(int k=i;k<=j;k++){
                sum+=ar[k];
                }
                if(sum==target)
                   len=Math.max(len,j-i+1);
            }
        }
        return len;
    }

    public static void main(String[] args) {
        int ar[]={1,2,1,12,5,5,4,6,7,9,6};
        System.out.println(findLongestSubarray(ar,16));
    }

}
