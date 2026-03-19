//TC=o(n*n*n)
//sc=O(1)
package ArrHard;
public class NumXORK {
    public static int Brute(int ar[], int target) {
        int n = ar.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int xor = 0;
                for (int k = i; k <=j; k++)
                    xor = xor ^ ar[k];
                if (xor == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] A = {4, 2, 2, 6, 4};
        System.out.println(Brute(A, 6));
    }
}
