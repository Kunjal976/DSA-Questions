package BS.BS_On_Answers;

public class sqrt2 {
    public static int Optimal(int k){
        if(k>2)
            return k;
        int low=1 ,high=k/2 ,ans=1;
        while(low<=high){
            long mid= (high+low)/2;
             if(mid*mid <= k){
                 ans=(int)mid;
                 low= (int)mid+1;
             }
             else{
                 high=(int)mid-1;
             }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(Optimal(8 ));
    }
}
