package BS.BS1D;
//1212345
//345
public class REMnum {
    public static int[] rem(int ar[]){
        int n=ar.length;
        int ans[]=new int[ar.length];
        int k=0;
        int i=0,j=n-1;
        while(i<j){
            if(ar[i]==ar[j]){
                i++;
                j--;
            }
            else{
                ans[k]=ar[i];
                k++;
                i++;

            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int ar[]={1,2,1,2,3,4,5};
        int ans[]=rem(ar);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]);
        }
    }
}
