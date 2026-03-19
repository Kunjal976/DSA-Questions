//TC=O(2* nlogn)
//sc=O(n)
package ArrHard;
import java.util.ArrayList;

public class RevPair2 {
    public static int Optimal(int ar[]) {
        int n = ar.length;
        return mergeSort(ar, 0, n - 1);
    }

    private static int mergeSort(int ar[], int low, int high) {
        int count = 0;
        if (low >= high) return count;
        int mid = (high + low) / 2;
        count += mergeSort(ar, low, mid);
        count += mergeSort(ar, mid+1, high);
        count += countPairs(ar, low, mid, high);
        merge(ar, low, mid, high);
        return count;
    }
     // {40, 25, 19, 12, 9, 6, 2}
    public static int countPairs(int ar[], int low, int mid, int high) {
        int right = mid + 1;
        int cnt = 0;
        for (int i = low; i <= mid; i++) {
            while (right <= high && ar[i] > 2* ar[right])
                right++;
            cnt += (right - (mid + 1));
        }
        return cnt;
    }
// {40, 25, 19, 12, 9, 6, 2}
    public static void merge(int ar[], int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid + 1;

        while (left <= mid && right <= high) {
            if (ar[left] <= ar[right]) {
                temp.add(ar[left++]);
            } else {
                temp.add(ar[right++]);
            }
        }
       // {40, 25, 19, 12, 9, 6, 2}
        while (left <= mid) {
            temp.add(ar[left++]);
        }
        while (right <= high) {
            temp.add(ar[right++]);
        }
        for (int i = low; i <= high; i++) {
            ar[i] = temp.get(i - low);
        }
    }

    public static void main(String[] args) {
        int ar[] = {40, 25, 19, 12, 9, 6, 2};
        System.out.println(Optimal(ar));
    }
}
