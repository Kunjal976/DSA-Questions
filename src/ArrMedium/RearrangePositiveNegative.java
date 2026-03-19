//tc=O(n+n/2)
//sc=O(n/2 +n/2)=O(n)

package ArrMedium;
import java.util.ArrayList;
public class RearrangePositiveNegative {
    public static int[] BruteForce(int ar[]){
        ArrayList<Integer> positive=new ArrayList<>(); //sc= n/2
        ArrayList<Integer> negative=new ArrayList<>();  //sc= n/2

        for(int i=0;i<ar.length;i++){ //O(n)
            if(ar[i]<0){
               negative.add(ar[i]);
            }
            else{
                positive.add(ar[i]);
            }
        }
        for(int i=0;i<ar.length/2;i++){  //O(n/2)
            ar[2*i]=positive.get(i);
            ar[2*i +1]=negative.get(i);
        }
        return ar;
    }

    public static void main(String[] args) {
        int ar[]={1,-3,-2,0,7,-4};
        int ans[]=BruteForce(ar);
        for (int i = 0; i < ans.length ; i++) {
            System.out.print(ans[i]+"\t");
        }
    }
}
