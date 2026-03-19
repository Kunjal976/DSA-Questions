//Upper Bound = index of the first element which is > x
//tc=O(n)
//sc=O(1)
package BS.BS1D;
public class UpperBound {
    public static int Brute(int ar[],int x){
        for(int i=0;i<ar.length;i++){
            if(ar[i]>x)
                return i;
        }
        return ar.length;
    }
    public static void main(String args[]){
        int ar[]={3,4,4,5,8,15,19};
        System.out.println(Brute(ar,4));
    }
}
