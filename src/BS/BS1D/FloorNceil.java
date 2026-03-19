package BS.BS1D;

public class FloorNceil {
    public  static int findFloor(int ar[],int x){
        // largest element in arr[] that is less than or equal to x
        int low=0,high=ar.length-1;
        int ans=-1;
        while(low<=high){
            int mid=(high+low)/2;
            if(ar[mid]<=x){
                ans=ar[mid];
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
    // smallest no which is greqter or equal to x
    public static int findCeil(int ar[],int x){
        int low=0,high=ar.length-1;
        int ans=-1;
        while(low<=high){
            int mid=(high+low)/2;
            if(ar[mid]>=x){
                ans=ar[mid];
                high=mid-1;
            }
            else{
                low=mid+1;

            }
        }
        return ans;
    }
    public static int[] answer(int ar[],int x){
    int f=findFloor(ar,x);
    int c=findCeil(ar,x);
    return new int[]{f,c};
    }
    public static void main(String args[]){
        int ar[]={1,2,2,5,5,7,8,9};
        int k[]=answer(ar,4);
        System.out.println(k[0]+" "+k[1]);
    }
}
