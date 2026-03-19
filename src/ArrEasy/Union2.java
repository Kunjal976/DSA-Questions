package ArrEasy;//tc=O(n)
//sc=

import java.util.ArrayList;
public class Union2 {
    public static ArrayList<Integer> printUnion(int ar1[],int ar2[]){
      int i=0,j=0;
      int n= ar1.length;
      int m= ar2.length;
      ArrayList<Integer> res= new ArrayList<>();
      while(i<n && j<m) {
          if (ar1[i] < ar2[j]) {
              if (res.isEmpty() || res.get(res.size() - 1) != ar1[i])
                  res.add(ar1[i]);
              i++;
          } else if (ar1[i] > ar2[j]) {
              if (res.isEmpty() || res.get(res.size() - 1) != ar2[j])
                  res.add(ar2[j]);
              j++;
          } else { //if both are equal
              if (res.isEmpty() || res.get(res.size() - 1) != ar1[i])
                  res.add(ar1[i]);
              i++;
              j++;
          }
      }
      while (i < n) {
              if( res.get(res.size()-1)!=ar1[i]){
                  res.add(ar1[i]);}
                  i++;
              }

      while(j<m){
              if(res.get(res.size()-1)!=ar2[j]){
                  res.add(ar2[j]);
                  j++;
              }
      }

      return res;
    }

    public static void main(String[] args) {
        int ar1[]={1,1,2,3,5,8,10};
        int ar2[]={1,5,7,7};
        ArrayList<Integer> ans=printUnion(ar1,ar2);
        for (int i = 0; i <ans.size() ; i++) {
            System.out.print(ans.get(i)+"\t");
        }
    }
}
