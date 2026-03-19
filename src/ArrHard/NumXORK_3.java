package ArrHard;
import java.util.*;
public class NumXORK_3 {
    public static int Optimal(int ar[],int k){
        int n= ar.length;
        HashMap<Integer,Integer>  ans=new HashMap<>();
        ans.put(0,1);
        int x=0,count=0;      //4 2 2 6 4
        for(int num:ar){
            x^=num;
            int target=x^k;
            if(ans.containsKey(target))
                count+=ans.get(target);

            ans.put(x,ans.getOrDefault(x,0)+1);
        }
        return count;

    }
        public static void main(String[] args) {
            int[] A = {4, 2, 2, 6, 4};
            int k = 6;
            System.out.println(Optimal(A, k));
        }
    }

