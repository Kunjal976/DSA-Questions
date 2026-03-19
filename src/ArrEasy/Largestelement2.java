package ArrEasy;

//O(n)
public class Largestelement2 {
    public static int findLargest(int ar[]){
        int n=ar.length;
        int largest=ar[0];
        for(int i=1;i<n;i++){
            if(largest<ar[i]){
                largest=ar[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int ar[]={5,4,7,3,2,1,5};
        System.out.println(findLargest(ar));
    }
}
