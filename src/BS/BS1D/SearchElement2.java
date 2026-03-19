package BS.BS1D;

public class SearchElement2 {
    public static int Optimal(int ar[],int target){
        int low=0,high=ar.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(ar[mid] ==target)
                return mid;
            //if left part is sorted
            if(ar[low] <=ar[mid]){
                if(ar[low]<=target && target < ar[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            ///if right part is sorted
            else{  // If target lies within sorted right part
                if(ar[mid]<target && target<=ar[high]){
                    low=mid+1;
                }
                // Else, search in left half
                else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;
        int result = Optimal(nums, target);

        System.out.println(result);
    }
}
