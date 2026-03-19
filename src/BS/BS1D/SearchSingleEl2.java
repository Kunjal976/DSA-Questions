//tc=O(n)
package BS.BS1D;
public class SearchSingleEl2 {
    public static int Brute2(int ar[]){
        int n=ar.length;
        int ans=0;
        for(int i=0;i<n;i++){
            ans=ans^ar[i];
        }
        return ans;
    }
    public static void main(String args[]){
        int ar[]={1,1,1,2,2,2,2,3,4,4,4,5,5,5};
        System.out.println(Brute2(ar));
    }
}
