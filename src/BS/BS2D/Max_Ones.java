package BS.BS2D;

public class Max_Ones {
    public static int  Brute(int mat[][],int n,int m) {
        int max = 0;
        int idx = -1;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < m; j++) {
                count += mat[i][j];
            }
            if (count > max) {
                max = count;
                idx = i;
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        int mat[][]={
                {1,1,1},
                {0,0,1},
                {0,0,0}
        };
        int n=3,m=3;
        System.out.print(Brute(mat,3,3));
    }
}
