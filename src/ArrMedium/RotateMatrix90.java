//tc=O(n*n)
//sc=O(n*n)
package ArrMedium;
public class RotateMatrix90 {
    public static int[][] rotatate90(int mat[][]){
        int n= mat.length;
        int ans[][]=new int[n][n];

        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                ans[j][n-i-1]=mat[i][j];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for(int i=0;i< mat.length;i++){
            for(int j=0;j<mat.length;j++){
                System.out.print(mat[i][j]+"\t");
            }
            System.out.println();
        }
        int result[][]=rotatate90(mat);
        for(int i=0;i< mat.length;i++){
            for(int j=0;j<mat.length;j++){
                System.out.print(result[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
