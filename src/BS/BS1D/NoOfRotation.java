package BS.BS1D;
//tc=O(n)
public class NoOfRotation {
    public static int Brute(int ar[]){
        int minVal=ar[0];
        int min=0;
        for(int i=1;i<ar.length;i++){
            if(minVal>ar[i]){
                minVal=ar[i];
                min=i;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int ar[]={3,4,5,1,2};
        System.out.println(Brute(ar));
    }
}
