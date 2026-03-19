// tc=O(nlogn)+(n)
//sc=O(n)

package ArrMedium;
import java.util.HashMap;
public class MajorityElement2 {
    public static int Brute(int ar[]){
        int n=ar.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        //O(nlogn) -logn for ordered map;nis for loop
        for(int i:ar){
            map.put(i,map.getOrDefault(i,0)+1);
        }//O(n)
        for(int key: map.keySet()){
            if(map.get(key) >n/2)
                return key;
        }
    return -1;
    }
    public static void main(String[] args) {
        int ar[]={1,1,1,2,2};

        System.out.println(Brute(ar));
    }
}
