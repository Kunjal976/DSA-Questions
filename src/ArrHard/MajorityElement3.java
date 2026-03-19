//tc=O(n)
//sc=O(1)
package ArrHard;
import java.util.ArrayList;
import java.util.List;

public class MajorityElement3 {
    public static List<Integer> findMajor(int ar[]){
           int n=ar.length;
           int count1=0,count2=0;
           int element1=Integer.MIN_VALUE,element2=Integer.MIN_VALUE;
           for(int i=0;i<n;i++){
               if(count1==0 && element2!=ar[i]){
                   count1=1;
                   element1=ar[i];
               }
               else if(count2==0 && element1!=ar[i]){
                   count2 = 1;
                   element2=ar[i];
               }
               else if(ar[i]==element1)
                   count1++;
               else if(ar[i]==element2)
                   count2++;

               else{
                   count1--;
                   count2--;
               }
           }
           // Verifying candidates
        count1=0;
        count2=0;
           for(int i:ar){
               if(i==element1)
                   count1++;
               else if (i==element2)
                   count2++;
           }
        //if counts=n/3 add them to list
        List<Integer> ans=new ArrayList<>();
           if(count1>n/3)
               ans.add(element1);
           if(count2>n/3)
               ans.add(element2);

        return ans;
    }

    public static void main(String[] args) {
        int ar[]= {1,2,2,3,3,4,4,4,4,4};
        List<Integer> ans =findMajor(ar);
        System.out.println(ans);
    }
}
