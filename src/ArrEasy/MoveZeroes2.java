package ArrEasy;

//tc=O(n)
public class MoveZeroes2 {
    public static int[] Move0ToEnd(int ar[]){
        int n=ar.length;
        int j=0;
        for(int i=0;i<n;i++) {
            if (ar[i] != 0) {
                int tem = ar[i];
                ar[i] = ar[j];
                ar[j] = tem;

                j++;
            }
        }
        return ar;
    }
    public static void main(String args[]){
        int ar[]={0,1,1,2,0,5,0};
        int ans[]=Move0ToEnd(ar);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+"\t");
        }
    }
}
