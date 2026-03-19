package BS.BS1D;

public class SearchElement {
    public static int Brute(int ar[],int target){
        int n=ar.length;
        for (int i=0;i<ar.length;i++) {
            if(ar[i]==target)
                return i;
        }
         return -1;
    }

    public static void main(String[] args) {
        int ar[]={7,8,9,1,2,3,4,5,6};
        System.out.println(Brute(ar,1));
    }
}
