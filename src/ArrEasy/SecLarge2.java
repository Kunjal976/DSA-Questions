package ArrEasy;

//O(n)
public class SecLarge2 {
    public static int printSecLarge(int arr[]){
        int n=arr.length;
        if (n < 2) return -1;
        int large = Integer.MIN_VALUE;
        int second_large = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > large) {
                second_large = large;
                large = arr[i];
            } else if (arr[i] > second_large && arr[i] != large) {
                second_large = arr[i];
            }
        }
        return second_large;
    }


    public static void main(String[] args) {
        int ar[]={5,1,5};
        System.out.println(printSecLarge(ar));
    }
}
