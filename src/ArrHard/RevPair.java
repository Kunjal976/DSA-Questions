//tc=O(n*n)
//sc=O(1)
package ArrHard;
public class RevPair {
    public static int brute(int ar[]){
        int n=ar.length;
        int count=0;
        for (int i = 0; i < n; i++) {
           for(int j=i+1;j<n;j++){
               if( ar[i] > 2*ar[j]){
                   count++;
               }
           }
        }
        return count;
    }

    public static void main(String[] args) {
        int ar[]={40,25,19,12,9,6,2};
        System.out.println(brute(ar));
    }
}
