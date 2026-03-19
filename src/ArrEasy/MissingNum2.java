package ArrEasy;//tc= O(2n)
//sc=O(n)

import java.util.HashSet;
public class MissingNum2 {
    public static int BetterCode(int ar[]){
        int n=ar.length;
        HashSet<Integer> ans=new HashSet<>();

        for(int i : ar){
             ans.add(i);
         }
        for(int i=1;i<=n;i++){
            if(!ans.contains(i)){
                return i;
            }
        }
return -1;
    }

    public static void main(String[] args) {
        int arr[]={1,0,2};
        int ans=BetterCode(arr);
        System.out.println(ans);
    }
    }
