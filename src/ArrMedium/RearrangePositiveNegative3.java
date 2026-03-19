package ArrMedium;

import java.util.ArrayList;

// when positive and negative elements are not same quantity
public class RearrangePositiveNegative3   {
    public static int[] Reaarange(int ar[]){
        int n=ar.length;
        ArrayList<Integer> pos= new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();

        for(int i:ar){
            if(i>=0)
                pos.add(i);
            else
                neg.add(i);
        }

        int result[]=new int[n];
        int i=0, //even idx for +ve
        j=1;     //odd for neg
        int p=0,//pointer for pos
        q=0;   //pointer for neg

        //filling positives on even indexes
        while(p< pos.size() && i<n){
            result[i]=pos.get(p);
            p++;
            i+=2;
        }
        //filling negatives on odd indexes
        while (q< neg.size()&& j<n){
            result[j]= neg.get(q);
            q++;
            j+=2;
        }
        int k=0;
        while(p< pos.size()){
            result[k]=pos.get(p);
            p++; k++;
        }
        while (q<neg.size()){
            result[k]=neg.get(q);
            q++;
            k++;
        }
        return result;
    }
    public static void main(String[] args) {
        int ar[]={1,-3,-2,0,8,7,-4,1,7};
        int ans[]=Reaarange(ar);
        for (int i = 0; i < ans.length ; i++) {
            System.out.print(ans[i]+"\t");
        }
    }


}
