package ArrMedium;

public class CountSubArrays {
    public static int SubArr(int ar[],int k){
        int n = ar.length;
        int count = 0;
        for (int i = 0; i <n ; i++) {
            for (int j = i; j <n ; j++) {
                 int sum=0;
                for (int l = i; l <=j; l++) {
                    sum+=ar[l];
                }
                if(sum == k){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int ar[]={1,1,1};
        int k=2;
        System.out.println(SubArr(ar,k));
    }
}
