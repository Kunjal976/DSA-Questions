//tc=O(n! *n)
// sc=O(n!)   v
package ArrMedium;
import java.util.ArrayList;
import java.util.List;

public class NextPermutation {
    public static List<Integer> findNewPermutation(int ar[]){
        int n=ar.length;
        List<List<Integer>> all=new ArrayList<>();
        //generate all permutations
        permute(ar,0,all);
        List<Integer> current= new ArrayList<>();
        for (int i:ar){
            current.add(i);
        }
        for (int i = 0; i <all.size() ; i++) {
            if(all.get(i).equals(current)){
                if(i== all.size()-1){
                    return all.get(0);
                }
                return all.get(i+1);
            }
        }
        return current;
    }
    private static void permute(int ar[],int start,List<List<Integer>>all){
        if(start==ar.length){
            List<Integer> temp=new ArrayList<>();
            for (int i :ar)
                temp.add(i);
            all.add(new ArrayList<>(temp));
            return;
        }
        for (int i = start; i < ar.length; i++) {
            swap(ar,i,start);
            permute(ar,start+1,all);
            swap(ar,i,start);
        }
    }
    private static void swap(int ar[],int i,int j){
        int temp=ar[i];
        ar[i]=ar[j];
        ar[j]=temp;
        }


public static void main(String[] args) {
    int ar[]={1,2,3};
    List<Integer> result=new ArrayList<>();
    result= findNewPermutation(ar);
    System.out.println(result);


}
}
