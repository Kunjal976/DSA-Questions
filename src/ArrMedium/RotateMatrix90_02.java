package ArrMedium;

public class RotateMatrix90_02 {
    public static void rotateClockwise(int mat[][]){
        int n=mat.length;
        //transpose of matrix
        for(int i=0;i<n;i++){
            for (int j = i+1; j<n ; j++) {
                 int temp=mat[i][j];
                 mat[i][j]=mat[j][i];
                 mat[j][i]=temp;
            }
        }
        //Reverse each row
        for(int i=0;i<n;i++){

            int left=0,right=n-1;
            while(left<right){
                int temp=mat[i][left];
                mat[i][left]=mat[i][right];
                mat[i][right]=temp;
                left++;
                right--;
            }
        }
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
        rotateClockwise(mat);
        for(int i=0;i< mat.length;i++){
            for(int j=0;j<mat.length;j++){
                System.out.print(mat[i][j]+"\t");
            }
            System.out.println();
        }
    }
}

