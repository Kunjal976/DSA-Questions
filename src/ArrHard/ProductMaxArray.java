//tc=O(n*n)
//sc=O(1)
package ArrHard;
public class ProductMaxArray {
    public static int Brute(int ar[]){
        int n=ar.length;
        int maxproduct=ar[0];
        for (int i = 0; i <n ; i++) {
            int product=1;
            for (int j = i+1; j <n ; j++) {
                 product*=ar[j];
                 maxproduct=Math.max(product,maxproduct);

            }
        }
        return maxproduct;
    }

    public static void main(String[] args) {
        int ar[]= {2, 3, -2, 4};
        System.out.println(Brute(ar));
    }
}
