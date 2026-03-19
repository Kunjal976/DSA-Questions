package ArrEasy;

public class DstepsLeft {
    public static int[] BruteForce(int ar[],int k){
       int n=ar.length;
        k=k%n;
        for(int i=0;i<k;i++){
            int temp=ar[0];
            for(int j=0;j<n-1;j++){
                ar[j]=ar[j+1];
            }
            ar[n-1]=temp;
        }
        return ar;
    }

    public static void main(String[] args) {
        int ar[]={1,2,3,4,5,6};
        int k=4;
        System.out.print("hellooo the ans ils this: ");

        int ans[]=BruteForce(ar,k);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+"\t");
        }
    }
}
