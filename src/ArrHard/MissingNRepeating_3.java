//tc=O(n)
//sc=O(1)
package ArrHard;
public class MissingNRepeating_3 {
    public static int[] Optimal1(int ar[]){
        int n=ar.length;
        int repeating=-1,missing=-1;
        int sumOfAllNaturalNum= n*(n+1)/2;
        int sumOfAllNaturalNum_Square=(n*(n+1)*(2*n+1))/6;

        int sum=0; int sumSquare=0;     //x=repetitive
        for (int i = 0; i < n; i++) {    //y=missing
            sum+=ar[i];
            sumSquare+=ar[i]*ar[i];
        }
        int j=sum-sumOfAllNaturalNum;
        int k=sumSquare-sumOfAllNaturalNum_Square;

        // calculate x+y
        k=k/j;
        int x=(k+j)/2;
        int y=x-j;

        return new int[]{x,y};
    }

    public static void main(String[] args) {
        int ar[]= {3, 1, 2, 5, 4, 6, 7, 5};
        int ans[]=Optimal1(ar);
        System.out.println("the repeating and missing number is: {"+ ans[0]+","+ans[1]+"}");

    }
}
