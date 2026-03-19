package ArrEasy;

public class remDup2{
    public static int[] findUniqueArray(int ar[]){
        int n=ar.length;
        int i=0;
        int j=1;
        while(j<n){
            if(ar[i]!=ar[j]){
                ar[i+1]=ar[j];
                i++;
            }
            j++;
        }
        int k[]=new int[i+1];
        for (int l = 0; l <k.length ; l++) {
            k[l]=ar[l];
        }
        return k;
    }

    public static void main(String[] args) {
        int ar[]={1,1,1,2,2,2,3,3,3};
        int k[]= findUniqueArray(ar);
        for(int i = 0; i <k.length ; i++) {
            System.out.print(k[i]+"\t");
        }
    }
}