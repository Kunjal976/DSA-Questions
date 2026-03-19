package ArrEasy;

public class MaxConsecutiveOnes {
    public static int FindMaxOnes(int ar[]){
        int n=ar.length;
        int count=0;
        int max=0;
        for(int i=0;i<n;i++){
            if(ar[i]==1){
                count++;
                max=Math.max(count,max);
            }
            count=0;
        }
        return max;
    }
    public static void main(String[] args) {
        int ar[]={1,2,4,5};
        System.out.println(FindMaxOnes(ar));

    }}
