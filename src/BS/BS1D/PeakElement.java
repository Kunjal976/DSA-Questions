//tc=O(n)
package BS.BS1D;
public class PeakElement {
    public static int Brute(int ar[]){
        int n=ar.length;
        for(int i=0;i<n;i++){
            if((i==0 || ar[i-1]<ar[i])&&(i==n-1 || ar[i]>ar[i+1])){
                      return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int ar[]={1, 3, 20, 4, 1, 0};
        int k= Brute(ar);
        System.out.println(k);
    }
}
