//tc=O(2n)
//sc=O(1)
package ArrHard;
public class MissingNRepeating_2 {
    public static int[] Better(int ar[]){
        int n=ar.length;
        int hash[]=new int[n+1];
        //ar[i] ko  hash ke i th idx me dalna h
        for(int i=0;i< n;i++){
            hash[ar[i]]++;
        }
        int repeating=1,missing=-1;
        for (int i = 1; i < hash.length; i++) {
            if(hash[i]==2)
                repeating=i;
            else if(hash[i]==0)
                missing=i;

            if(repeating!=-1 && missing !=-1)
                 break;
        }
        return new int[]{repeating,missing};
    }
    public static void main(String[] args) {
        int ar[]= {3, 1, 2, 5, 4, 6, 7, 5};
        int ans[]=Better(ar);
        System.out.println("the repeating and missing number is: {"+ ans[0]+","+ans[1]+"}");

    }
}
