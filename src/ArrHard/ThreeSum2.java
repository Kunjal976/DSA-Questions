//tc=O(n*n* log(no. of triplets)
//sc=O(2 * no. of the unique triplets) +O(n)
/// for storing  data in list and  set data structure  + sorting elements
package ArrHard;
import java.util.*;
public class ThreeSum2 {
    public static List<List<Integer>> Better(int ar[]){
        Set<List<Integer>> ans=new HashSet<>();
        int n= ar.length;
        for(int i=0 ; i < n;i++){
            Set<Integer> seen=new HashSet<>();
            for(int j= i + 1; j < n;j++){
                int third= -(ar[i]+ar[j]);
                if(seen.contains(third)){
                    List<Integer> temp=Arrays.asList(ar[i],ar[j],third);
                    Collections.sort(temp);
                    ans.add(temp);
                }
                seen.add(ar[j]);
            }
        }
        return new ArrayList<>(ans);
    }

    public static void main(String[] args) {
        int ar[]={-1, 0, 1, 2, -1, -4};
        List<List<Integer>> res=Better(ar);
        System.out.println(res);
    }
}
