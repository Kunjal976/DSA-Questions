
//tc=O(n)
//sc=O(1)
package BS.BS1D;
///Lower Bound = index of the first element which is ≥ x
public class LowerBound {
    public static int brute(int ar[],int x){
        for(int i=0;i<ar.length;i++){
            if(ar[i]>=x){
                return i;
            }
        }
        return ar.length;
    }
    public static void main(String args[]){
        int ar[]={3,5,8,15,19};
        System.out.println(brute(ar,4));
    }
}
