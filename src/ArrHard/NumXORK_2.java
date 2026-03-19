
package ArrHard;
public class NumXORK_2{
    public static int Better(int ar[],int target){
        int n=ar.length;
        int count=0;
        for (int i = 0; i <n ; i++) {
            int xor=0;
            for (int j = i; j <n ; j++) {
                xor^=ar[j];
                if(xor==target){
                 count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] A = {4, 2, 2, 6, 4};
        System.out.println(Better(A, 6));
    }
}
