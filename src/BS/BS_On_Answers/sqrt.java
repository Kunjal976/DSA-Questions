//tc=O(k)
package BS.BS_On_Answers;
public class sqrt {
    public static int Brute(int k){
        int ans=1;
        for(int i=0;i<=k;i++){
            if(i*i <= k){
               ans=i;
            }
            else{
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int k=28;
        System.out.println(Brute(k));
    }
}
