//tc=O(n)
//sc=O(1)
package BS.BS1D;
public class CountOccurrences {
    public static int Brute(int ar[],int x){
        int n=ar.length;
        int count=0;
        for (int i = 0; i <ar.length ; i++) {
            if(ar[i]==x)
                count++;

        }
        return count;
    }

    public static void main(String[] args) {
        int ar[]={2,4,6,8,8,8,11,13};
        System.out.println(Brute(ar,8));
    }
}
