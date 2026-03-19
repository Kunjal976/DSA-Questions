package BS.BS1D;
public class SearchSingleEl3 {
    public static int Optimal(int ar[]){
        int n=ar.length;
        if(n==1)
            return ar[0];
        if(ar[0]!=ar[1])
            return ar[0];
        if(ar[n-1] != ar[n-2])
            return n-2;

    return n;}
}
