package ArrEasy;

// tc = O(n)
//sc=O(n)
public class MoveZeroes {
    public static int[] putZeroesAtTheEnd(int ar[]){
         int n=ar.length;
         int temp[]=new int[n];
         int idx=0;
         for(int i=0;i<n;i++){
             if(ar[i]!=0){
                 temp[idx]=ar[i];
                 idx++;
             }
         }
         for(int i=0;i<n;i++){
             ar[i]=temp[i];
         }
    return ar;
    }

    public static void main(String[] args) {
        int ar[]={0,1,0,5,5,6,8,1,2};
        int k[]=putZeroesAtTheEnd(ar);
        for (int i = 0; i < k.length; i++) {
            System.out.print(k[i]+"\t");
        }
    }
}
