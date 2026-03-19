package ArrHard;
import java.util.*;
public class FourSUM2 {
    public static List<List<Integer>> Better(int ar[],int target){
        int n=ar.length;
        Set<List<Integer>> ans=new HashSet<>();
        for (int i = 0; i <n ; i++) {
            for (int j = i+1; j <n; j++) {
                HashSet<Integer> seen=new HashSet<>();
                for (int k = j+1; k <n ; k++) {
                   long required=(long) target-ar[i]-ar[j]-ar[k];
                   if(seen.contains((int) required)){
                    List<Integer> temp=Arrays.asList(ar[i],ar[j],ar[k],(int)required);
                    Collections.sort(temp);
                    ans.add(temp);
                   }
                    seen.add(ar[k]);
                }
            }
        }
        return new ArrayList<>(ans);
    }
    public static void main(String args[]){
        int ar[]={4,-4,-4,0,-6,-2};
        List<List<Integer>> a=Better(ar,-4);
        System.out.println(a);
    }
}
