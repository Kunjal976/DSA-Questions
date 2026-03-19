
package ArrHard;
import java.util.*;
public class ProductMaxArray2 {
    public static int Optimal1(int ar[]){
        int n=ar.length;
        int prefix=1,suffix=1;
        int ans=Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(prefix==0)
                prefix=1;
            if(suffix==0)
                suffix=1;
            prefix*=ar[i];
            suffix*=ar[n-i-1];
            int k=Math.max(prefix,suffix);
            ans=Math.max(ans,k);
        }
        return ans;
    }

    public static void main(String[] args) {
        int ar[]= {2, 3, -2, 4};
        System.out.println(Optimal1(ar));
    }
}
