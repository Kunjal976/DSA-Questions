package BS.BS1D;
//tc=O(logn)
public class SearchElement4 {
    public static boolean Optimal(int ar[],int target){
              int low=0,high=ar.length-1;
              boolean flag=false;

              while(low <=high){
                  int mid=(low+high)/2;
                  if(ar[mid]==target){
                      flag=true;
                      break;
                  }
                  else if(ar[mid]>target){
                      high=mid-1;
                  }
                  else{
                      low=mid+1;
                  }
              }
              return flag;
    }
    public static void main(String args[]){
        int ar[]={7, 8, 1, 2, 3, 3, 3, 4, 5, 6};
        System.out.println(Optimal(ar,3));
    }
}
