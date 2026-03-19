//tc=O(n*n) factorial done n times
//
package ArrHard;
import java.util.ArrayList;
import java.util.List;

public class PascalTriangle{
    public static long  findFactorial(int n){
        long fact=1;
        for (int i = 1; i <=n ; i++) {
            fact*=i;
        }
    return fact;
    }
    public static List<Long> findPascal(int n){
        List<Long> row=new ArrayList<>();
        for (int k = 0; k < n; k++) {
            //formula  (n-1)! / (k! * ((n-1)-k) !)

        long n1Fact= findFactorial(n-1);
        long kfact=findFactorial(k);
        long nk_fact=findFactorial((n-1)-k);
        long val=n1Fact/(kfact * nk_fact);
        row.add(val);
    }
        return row;
    }

    public static void main(String[] args) {
   int n=5;
   List<Long> ans=findPascal(n);
        for(long i:ans)
            System.out.print(i+"\t");

    }

}
