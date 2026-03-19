package ArrHard;

public class CountInversion2 {
         public static int InversionsOptimal(int ar[]){
             return mergeSort(ar,0,ar.length-1);
        }
        public static  int mergeSort(int ar[],int low,int high){
             int count=0;
             if(low>=high)
                 return count;
             int mid=(high+low)/2;
             count+=mergeSort(ar,low,mid);

             count+=mergeSort(ar,mid+1,high);

             count+=merge(ar,low,mid,high);

             return count;
    }
    private static int merge(int ar[],int low,int mid,int high){
             int temp[]=new int[high-low+1];
             int left=low, right=mid+1, k=0;
             int count=0;
             while(left<=mid && right<=high){
                 if(ar[left]<=ar[right]){
                     temp[k]=ar[left];
                     k++;left++;
                 }
                 else{
                     temp[k++]=ar[right++];
                     count+=(mid-left+1);
                 }
             }
             while(left<=mid){
                 temp[k++]=ar[left++];
             }
             while(right<=high){
                 temp[k++]=ar[right++];
             }
             for(int i=low;i<=high;i++)
                 ar[i]=temp[i-low];

             return count;

    }
    public static void main(String ars[]){
        int ar[]={4,1,5,2,3};
        System.out.println(InversionsOptimal(ar));
    }
}
