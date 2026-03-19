package BS.BS1D;

public class FindX_2 {
     public static int Reccursion(int ar[],int low,int high,int target){
         if(low>high)
             return -1;
         int mid=(low+high)/2;
          if(ar[mid]==target)
              return mid;
          else if(ar[mid]<target)
              return Reccursion(ar,mid+1,high,target);
          else
              return Reccursion(ar,low,mid-1,target);
     }
     public static int BS(int ar[],int target){
         return Reccursion(ar,0,ar.length-1,target);
     }

    public static void main(String[] args) {
        int ar[]={3, 4, 6, 7, 9, 12, 16, 17};
        System.out.println(BS(ar,6));
    }
}
