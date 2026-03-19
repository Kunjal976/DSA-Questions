//tc=O(n*n)
package ArrMedium;
public class StockBuyNSell {
    public static int findMax(int ar[]){
        int n=ar.length;
        int maxProfit=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(ar[j]>ar[i]){
                   int ans= ar[j]-ar[i];
                   maxProfit=Math.max(maxProfit,ans);
                }
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        System.out.println(findMax(arr));
    }
}
