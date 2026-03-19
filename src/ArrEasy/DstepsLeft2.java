package ArrEasy;

public class DstepsLeft2 {
    public static int[] OptimalSol(int ar[],int k){
        int n=ar.length;
        k=k%n;
        rev(ar,0,k-1);
        rev(ar,k,n-1);
        rev(ar,0,n-1);
    return ar;
    }
    public static void rev(int ar[],int left,int right){
        while(left<right){
            int temp=ar[left];
            ar[left]=ar[right];
            ar[right]=temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int ar[]={1,2,3,4,5,6};
        int ans[]=OptimalSol(ar,4);
        for (int i = 0; i <ans.length ; i++) {
            System.out.print(ans[i] + "\t");
        }
    }

}
