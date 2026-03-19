package ArrEasy;//tc=O(n)+O(m)
//sc=O(m)
// n=size of array,m=size of hashmap =n/2 +1

import java.util.HashMap;

public class AppearOnce3 {
    public static int findAppearanceOne(int ar[]){
  HashMap<Integer,Integer> ans = new HashMap<>();
  //counting freq
   for(int num:ar){
       ans.put(num,ans.getOrDefault(num,0)+1);
   }
   //return element with more than 1 freq
   for(int num:ar){
       if(ans.get(num)==1)
           return num;
   }

   return -1;
    }
    public static   void main(String args[]){
        int ar[]={2,5,3,5,2};
        System.out.println(findAppearanceOne(ar));
    }
}
