package BS.BS1D;
//tc=O(n)
public class SearchElement3 {
    public static boolean Brute(int ar[],int k){
        for(int i:ar){
            if(i==k)return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int ar[]={7, 8, 1, 2, 3, 3, 3, 4, 5, 6};
        System.out.println(Brute(ar,3));
    }
}
