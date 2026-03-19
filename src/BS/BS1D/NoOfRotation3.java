package BS.BS1D;

public class NoOfRotation3 {
    public static int Optimal(int ar[]){
        int low=0,high=ar.length-1;
        while(low<high){
            int mid=(high+low)/2;
            if(ar[mid]>ar[high]){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return low;
    }
    public static void main(String[] args) {

        int[] arr = {4,5,6,7,0,1,2,3};
        System.out.println(Optimal(arr));
}}
