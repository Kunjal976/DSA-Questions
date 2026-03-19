//Majority means the element should
// come atleast more than n/2 times
//O(nlogn)
package ArrMedium;
import java.util.Arrays;
public class MajorityElement {
    public static int Brute(int ar[]){
        Arrays.sort(ar);
        int mid=( ar.length)/2;
        return ar[mid];
    }

    public static void main(String[] args) {
        int ar[]={1,1,1,2,2};
        //int ar2[]={0,0,1,1,1,2,2,3,3,3,3};
        System.out.println(Brute(ar));
    }
}
