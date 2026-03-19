//tc=O(n*n*n* log(no. of unique triplets)
//sc=O( no. of the unique triplets)
package ArrHard;
import java.util.ArrayList;
import java.util.*;

public class ThreeSum {
    public static List<List<Integer>>  Brute(int ar[]){
       Set<List<Integer>> ans=new HashSet<>(); //sc=O( no. of the unique triplets)
       int n=ar.length;
       for(int i=0;i<n;i++){
           for (int j = i+1; j <n ; j++) {
               for (int k = j+1; k <n ; k++) {
                   if(ar[i]+ar[j]+ar[k]==0){                                    //sc=O( no. of the unique triplets)
                       List<Integer> temp=Arrays.asList(ar[i],ar[j],ar[k]);   //tc=O(log(mo of unique triplets)
                       Collections.sort(temp);
                       ans.add(temp);
               }
           }
       }
    }
       return new ArrayList<>(ans);

}

    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> res=Brute(arr);
        System.out.println(res);
    }}
