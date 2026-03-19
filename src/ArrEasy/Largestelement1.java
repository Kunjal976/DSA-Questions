package ArrEasy;//O(nlogn)+O(1)

import java.util.Arrays;
public class Largestelement1 {
    public static int findLargest(int ar[]){
        int n=ar.length;
        Arrays.sort(ar); //O(nlogn)
    return(ar[n-1]);//o(1)
    }

    public static void main(String[] args) {
        int ar[]={5,54,7,321,5};
        System.out.println(findLargest(ar));
    }
}
