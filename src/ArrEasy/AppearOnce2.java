package ArrEasy;//tc= O(n)
//sc=O(based on input size)

public class AppearOnce2 {
    public static int findAppearanceOne(int ar[]){
       int maxi= ar[0];
       ///findingthe max element in ar
        for (int i = 0; i <ar.length ; i++) {
            maxi=Math.max(maxi,ar[i]);
        }
        //declaring an array with maxi length
        int k[]=new int [maxi+1];
        // placing the ar elements on their index on hash array
        for(int i=0;i<ar.length;i++){
             k[ar[i]]++;
         }

        //finding the single element and return the answer
        for (int i = 0; i <ar.length; i++) {
            if(k[ar[i]]==1)
                return ar[i];
        }
        return -1;

    }
    public static   void main(String args[]){
        int ar[]={2,5,3,5,2};
        System.out.println(findAppearanceOne(ar));
    }
}
