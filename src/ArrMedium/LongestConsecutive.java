//O(n)+O(nlogn)
//sc=O(1)
package ArrMedium;
import java.util.Arrays;
public class LongestConsecutive {
    public static int Better(int ar[]){
        int n=ar.length;
        if(n==0)
            return 0;
        Arrays.sort(ar); //tc=O(nlogn)
        int count=0;
        int longest=1;
        int lastSmaller=Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
           if(ar[i]-1 ==lastSmaller){
               count++;
               lastSmaller=ar[i];
           }
           longest=Math.max(longest,count);
        }
        return longest;

    }

    public static void main(String[] args) {
       int ar[]={100, 200, 1, 2, 3, 4};
        System.out.println(Better(ar));
    }
}
