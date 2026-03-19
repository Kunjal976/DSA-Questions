//tc=O(n*n)
//sc=O(1)
package ArrHard;
public class MissingNRepeatingNum {
    public static int[] Brute(int ar[]){
        int n=ar.length;
        int repeating=-1,missing=-1;
        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 0; j < n ; j++) {
                if (ar[j] == i)
                    count++;
            }
            if (count == 2) {
                repeating = i;
            } else if (count == 0) {
                missing = i;
            }
            if (repeating != -1 && missing != -1) {
                break;
            }
        }
             return new int[]{repeating,missing};
    }

    public static void main(String[] args) {
        int ar[]= {3, 1, 2, 5, 4, 6, 7, 5};
        int ans[]=Brute(ar);
        System.out.println("the repeating and missing number is: {"+ ans[0]+","+ans[1]+"}");

    }
}
