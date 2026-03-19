//tc=O(n)
//sc=O(n)
package ArrMedium;
import java.util.ArrayList;
public class LeadersInArr2 {
    public static ArrayList<Integer> Optimal(int ar[]){
        int n=ar.length;
        ArrayList<Integer> ans=new ArrayList<>();
        int max=ar[n-1];
        ans.add(max);
        for(int i=n-2;i>=0;i--){
            if(ar[i]>max){
                ans.add(ar[i]);
                max=ar[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int ar[]={5,4,3,2,1};
        ArrayList<Integer> ans= Optimal(ar);
        for(int i:ans){
            System.out.print(i+"\t");
        }
    }
}
