package ArrEasy;//O(n)

public class CheckSortedArr {
    public static boolean findSort(int ar[]){
        int n=ar.length;
        for(int i=1;i<n;i++){
            if(ar[i]>=ar[i-1]){

            }
            else{
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int ar[]={1,2,3,4,5,6};
        System.out.println(findSort(ar));
    }
}
