package ArrMedium;

public class StockBuyNSell2 {
    public static int optimalApproach(int ar[]){
      int minimumElement=Integer.MAX_VALUE;
      int maxProfit=0;
        for (int i = 0; i <ar.length ; i++) {
            minimumElement=Math.min(minimumElement,ar[i]);
            maxProfit=Math.max(maxProfit,ar[i]-minimumElement);
        }
        return maxProfit;}

    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        System.out.println(optimalApproach(arr));
    }
}
