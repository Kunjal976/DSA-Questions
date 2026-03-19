//tc=O(n)
//sc=O(n)
package ArrHard;
import java.util.ArrayList;
import java.util.List;

public class PascalTriangle2 {

    // formula C(n,r) = C(n,r-1) * (n-k+1)/k
    // for C(n-1,r)=C(n-1,r-1) * ( (n-1)-k-1)/k) = C(n-1,r-1)* ( (n-k)/k)
    //   beacuse for n we have to take out n-1 th row
     public static List<Long> getNthRow(int n){
         List<Long> row= new ArrayList<>();
         long val=1;
         row.add(val);
         for (int r = 1; r <n ; r++) {
             val=val * (n-r)/r;
             row.add(val);

         }
         return row;
     }

    public static void main(String[] args) {
        int n=5;
        List<Long> ans=getNthRow(n);
        System.out.println(ans);
    }
}
