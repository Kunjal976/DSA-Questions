//O(nlogn)
package ArrMedium;
import java.util.Arrays;
public class SortbyOs1s2s {
    public static int[] BruteForce(int ar[]){
        Arrays.sort(ar);  //O(nlogn)
        return ar;
    }

    public static void main(String[] args) {
        int ar[]={0,0,1,2,0,1,1,2,0};
        BruteForce(ar);
        for (int i = 0; i <ar.length ; i++) {
            System.out.print(ar[i]+"\t");

        }
    }
}
