package ArrEasy;//tc O(n)
// sc O(n0
import java.util.*;

public class RemDup {
    public static int deleteDupplicate(int ar[]){

         Set<Integer> st = new HashSet<>();  // sc=O(n)

        for(int i:ar){              // n
             st.add(i);

         }
    return st.size();

    }

    public static void main(String[] args) {
        int ar[]={5,1,1,5,1,2,5};
        System.out.println(deleteDupplicate(ar));
    }
}
