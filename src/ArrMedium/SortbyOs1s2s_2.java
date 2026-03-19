//O(n)
package ArrMedium;
public class SortbyOs1s2s_2 {
    public static int[] BetterSolution(int ar[]) {
        int count_0 = 0, count_1 = 0, count_2 = 0;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] == 0)
                count_0++;
            else if (ar[i] == 1)
                count_1++;
            else
                count_2++;
        }
        for (int i = 0; i < count_0; i++)
            ar[i] = 0;

        for (int i = count_0; i < count_0 + count_1; i++)
            ar[i] = 1;

        for (int i = count_0 + count_1; i <  count_0 + count_1+count_2; i++)
            ar[i] = 2;

        return ar;
    }

    public static void main(String[] args) {
        int ar[] = {0, 0, 1, 2, 0, 1, 1, 2, 0};
        BetterSolution(ar);
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + "\t");

        }
    }
}
