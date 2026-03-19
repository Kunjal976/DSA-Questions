package ArrEasy;//tc=o(n+m)
//sc= O(n+m)

import java.util.HashSet;
import java.util.Set;

public class Union {
    public static int[] printUnion(int ar1[],int ar2[]){
        Set<Integer> s=new HashSet<>(); //O(n+m)
        for(int i:ar1){
            s.add(i);
        } //O(n)
        for(int i:ar2){
            s.add(i);
        }//O(m)
     int union[]=new int[s.size()]; //O(m+n)
     int idx=0;
     for(int i:s){
         union[idx]=i; //0(m+n)
         idx++;
     }
    return union;
    }

    public static void main(String[] args) {
        int ar1[]={1,3,5,7};
        int ar2[]={1,2,3,5,7,11};
       int ans[]= printUnion(ar1,ar2);
        for (int i = 0; i < ans.length ; i++) {
            System.out.print(ans[i]+"\t");
        }
    }
}
