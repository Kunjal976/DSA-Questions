package ArrEasy;

//tc=O(n)
//SC=o(1)
public class MissingNum3 {
    public static int  BetterOptimalSolution(int ar[]){
        int n=ar.length;
        int sum1=n*(n+1)/2;
        int sum2=0;
         for(int i=0;i<ar.length;i++){
             sum2 += ar[i];

         }
         return sum1-sum2;
    }

    public static void main(String[] args) {
        int ar[]={3,0,2,1};
        System.out.println(BetterOptimalSolution(ar));
    }
}
