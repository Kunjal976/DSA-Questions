package ArrEasy;

public class LinearSearch {
    public static int ps(int ar[],int key){
         for (int i=0;i< ar.length;i++){
             if(ar[i]==key){
                 return i;
             }
         }
         return -1;
    }

    public static void main(String[] args) {
        int ar[]={1,5,6,2,7};
        System.out.println(ps(ar,9));
    }
}
