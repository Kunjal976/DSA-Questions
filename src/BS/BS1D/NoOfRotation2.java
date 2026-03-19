package BS.BS1D;

public class NoOfRotation2 {
    public static int Better(int ar[]){

        for(int i=0;i< ar.length-1;i++){
            if(ar[i]>ar[i+1])
                return i+1;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 1, 2};
        System.out.println(Better(arr));
    }
}
