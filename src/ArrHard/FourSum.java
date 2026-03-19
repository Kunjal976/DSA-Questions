//tc=O(n*n*n* log(no. of unique triplets)
// 3 nested loops and triplets into the set O(log(no. of unique triplets))
//sc=O(2 * no. of the unique triplets) set data structure and list to store the triplets.
package ArrHard;
import java.util.*;
public class FourSum  {
    public static List<List<Integer>> Brute(int ar[],int target){
        int n=ar.length;
        Set<List<Integer>> ans=new HashSet<>();
        for(int i=0;i<n;i++){
            for (int j = i+1; j <n ; j++) {
                for (int k = j+1; k <n ; k++) {
                    for (int l = k+1; l <n ; l++) {
                        long sum=ar[i]+ar[j]+ar[k]+ar[l];
                        if(sum==target){
                            List<Integer> temp= Arrays.asList(ar[i],ar[j],ar[k],ar[l]);
                            Collections.sort(temp);

                            ans.add(temp);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(ans);
    }
        public static void main (String args[]){
        int ar[]={4,-4,-4,0,-6,-2};
            List<List<Integer>> a=Brute(ar,-4);
            System.out.println(a);
    }
}
