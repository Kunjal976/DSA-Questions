//O(n)

package ArrMedium;
public class SortbyOs1s2s_3 {
    public static int[] OptimalSolution(int ar[]){
        int left=0,mid=0,right=ar.length-1;
        while(mid<=right){
            if(ar[mid]==0){
                swap(ar,left,mid);
                left++;
                mid++;
            }
            else if(ar[mid]==1){
              mid++;
            }
            else{ //swap mid nd right element of ar
                swap(ar,mid,right);
                right--;
            }
        }
        return ar;
    }
    public static void swap(int[] ar, int i, int j) {
        int temp = ar[i];
        ar[i] = ar[j];
        ar[j] = temp;
    }


    public static void main(String[] args) {
        int ar[]={1,0,2,0,1,1};
        OptimalSolution(ar);
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i]);
        }
    }
}
