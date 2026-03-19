//tc=O(n*n)
package ArrMedium;
public class TwoSum {
    public static int[] returnIndex(int ar[],int target){
        int ans[]={-1,-1};
        for (int i = 0; i <ar.length ; i++) {
            for (int j = 0; j <ar.length ; j++) {
                 if(i==j)
                     continue;
                 if(ar[i]+ar[j]==target){
                     ans[0]=i;
                    ans[1]=j;
                 return ans;
                 }
            }

        }
        return ans;
    }

    public static void main(String[] args) {
        int ar[]={1,5,2,3,4};
        int ans[]=returnIndex(ar,6);
        for (int i=0;i< ans.length;i++)
            System.out.print(ans[i]+"\t");
    }
}
