//tc=O(n*n)
package ArrHard;
import java.util.*;
public class MajorityElement {
    public static List<Integer> findMajorElements(int ar[]){
        int n=ar.length;
        List<Integer> ls=new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            if(ls.size()==0 ||ls.get(0)!=ar[i]  &&  (ls.size()<2||ls.get(1)!=ar[i])){
                int count=0;
                for (int j = 0; j < n; j++) {
                    if(ar[j]==ar[i]){
                        count++;
                    }
                }
                if(count >n/3){
                    ls.add(ar[i]);
                }
            }
            if(ls.size()==2)
                break;
        }
        return ls;
    }
    //ar = {1, 1, 2, 1, 2, 7, 7, 7}

    public static void main(String[] args) {
        int ar[]={11, 33, 33, 11, 33, 11};
        List<Integer> ans = findMajorElements(ar);
        System.out.println(ans);
    }
}
