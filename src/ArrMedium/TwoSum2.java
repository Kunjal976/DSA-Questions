// tc=O(n)
// sc=O(n)

package ArrMedium;
import java.util.HashMap;
public class TwoSum2 {
   public static int[] findSUM(int ar[],int target){
       int result[]={-1,-1};
       HashMap<Integer,Integer> answer=new HashMap<>(); //logn
       for (int i = 0; i <ar.length ; i++) {            ///O(n)
           int num=ar[i];
           int complement=target - num;
           if(answer.containsKey(complement)){
               result[0]=answer.get(complement);
               result[1]=i;
               return result;
           }
           answer.put(ar[i],i);
       }
       return result;
   }

    public static void main(String[] args) {
        int ar[] = { 5, 3, 4};
        int ans[] = findSUM(ar, 6);
        for (int i = 0; i < ans.length; i++)
            System.out.print(ans[i] + "\t");
    }
}
