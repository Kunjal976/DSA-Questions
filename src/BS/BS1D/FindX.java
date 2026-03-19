// tc=O(logn) because of dividing array continously
//sc=O(1)
package BS.BS1D;
public class FindX {
    public static int Iterative(int ar[],int target){
        int n=ar.length;
        int low=0,high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(ar[mid]==target)
                return mid;
            else if(target> ar[mid])
                low=mid+1;
            else high=mid-1;
        }
        return -1;
    }
    public static void main(String args[]){
        int ar[]={3, 4, 6, 7, 9, 12, 16, 17};
        int target=6;
        System.out.println(Iterative(ar,target));
    }
}
