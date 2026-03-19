// tc=O(n*n)
//sc=O(n)

package ArrMedium;
import java.util.ArrayList;

public class LeadersInArr {
    public static ArrayList<Integer> FindLeader(int ar[]){
        int n=ar.length;
        ArrayList<Integer> ans=new ArrayList<>();
             for(int i=0;i<n;i++) {
                 boolean leader = true;
                 for (int j = i + 1; j < n; j++) {
                     if (ar[j] > ar[i]) {
                         leader = false;
                         break;
                     }
                 }
                 if (leader) {
                     ans.add(ar[i]);
                 }
             }
        return ans;
             }
    public static void main(String args[]){
        int array[]={10, 22, 12, 3, 0, 6};
        ArrayList<Integer> result= FindLeader(array);
//        System.out.println(result);
        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i)+"\t");
        }
        }
}
