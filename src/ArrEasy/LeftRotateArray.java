package ArrEasy;

// spaceC=O(1)
// tc=O(n)
public class LeftRotateArray {
    public static int[] onePlaceLeftRotate(int ar[]){
        int n=ar.length;
        int temp=ar[0];
        for(int i=1;i<n;i++){
            ar[i-1]=ar[i];
        }
        ar[n-1]=temp;

        return ar;
    }
       public static void main(String args[]){
            int ar[]={1,2,3,4,5};
            int ans[]=onePlaceLeftRotate(ar);
           for (int i = 0; i < ans.length; i++) {
               System.out.print(ans[i]+"\t");
           }
        }
}
