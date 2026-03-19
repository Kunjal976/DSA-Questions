package ArrEasy;
//tc=O(n)
public class AppearOnce4 {
    public static int findAppearanceOne(int ar[]){
        int xor=0;
        for (int i=0;i<ar.length;i++){
             xor=ar[i]^xor;
        }
        return xor;
    }


    public static void main(String args[]){
        int ar[]={2,5,3,5,2};
        System.out.println(findAppearanceOne(ar));
    }
}
