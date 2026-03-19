//tc=O(logn)
//sc=O(1)
//Upper Bound = index of the first element which is > x
package BS.BS1D;
public class UpperBound_2 {
    public static int Optimal(int ar[],int x){
        int low=0,high=ar.length-1;
        int ans= ar.length;
        while(low<=high){
            int mid=(low+high)/2;
            if(ar[mid]>x) {
                ans = mid;
                high = mid - 1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int ar[]={3,4,4,5,8,15,19};
        System.out.println(Optimal(ar,4));
    }
}
