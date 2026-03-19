// tc=O(n*logn)where insertion in the map takes logN time,
// and we are doing it for n elements
//sc=O(n) for map
package ArrHard;
import java.util.*;
public class MajorityElement2 {
    public static List<Integer> findMajorElements(int ar[]){
        int n=ar.length;
        List<Integer> ls=new ArrayList<>();
        HashMap<Integer,Integer> hs=new HashMap<>();
        int minimum=n/3 +1;
        for (int i = 0; i < n; i++) {
            hs.put(ar[i],hs.getOrDefault(ar[i],0)+1);
            if(hs.get(ar[i])==minimum){
                ls.add(ar[i]);
            }
            if(ls.size()==2)
                break;
        }
        return ls;
    }
    public static void main(String args[]){
        int ar[]={11, 33, 33, 11, 33, 11};
        List<Integer> L=findMajorElements(ar);
        System.out.println(L);
    }
}
