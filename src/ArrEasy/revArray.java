package ArrEasy;

public class revArray {
    public static int[] printRevArray(int ar[]){
        int n=ar.length;
        int i=0;
        int j=n-1;
        while(i<=j){
           int temp=ar[i];
           ar[i]=ar[j];
           ar[j]=temp;
           i++;j--;
        }
        return ar;
    }

    public static void main(String[] args) {
        int a[]={1, 2, 6, 7, 8};
        int arr[] = printRevArray(a);
        for(int i=0;i<5;i++){
            System.out.print(a[i]);
        }
    }
}
