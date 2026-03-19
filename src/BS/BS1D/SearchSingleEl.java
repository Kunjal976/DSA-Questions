//tc=O(n)
package BS.BS1D;
public class SearchSingleEl {
     public static int Brute(int ar[]){
         int n=ar.length;
         if(n==1)
            return ar[0];
         for(int i=0;i<n;i++){
             if(i==0){
                 if(ar[i] != ar[i+1])
                     return ar[i];
             }
             else if(i==n-1){
                 if(ar[i]!= ar[i-1])
                     return ar[i];
             }
             else{
                 if(ar[i] !=ar[i-1] && ar[i] !=ar[i+1])
                     return ar[i];
             }
         }
         return -1;
     }
     public static void main(String args[]){
         int ar[]={1,1,2,2,2,2,3,3,3,3,4,5,5,5};
         System.out.println(Brute(ar));
     }

}
