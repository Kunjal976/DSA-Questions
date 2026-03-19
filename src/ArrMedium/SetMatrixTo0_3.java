 //tc=O(n*m)
 //sc=O(1)
package ArrMedium;
public class SetMatrixTo0_3 {
    public static void Optimal(int mat[][]) {
        int m = mat.length;
        int n = mat[0].length;

        boolean firstRow = false;
        boolean firstCol = false;
        //check if first row has any zero
        for (int j = 0; j < n; j++) {
            if (mat[0][j] == 0) {
                firstRow = true;
                break;
            }
        }
        //check if first col has any zero
        for (int i = 0; i < m; i++) {
            if ((mat[i][0]) == 0) {
                firstCol = true;
                break;
            }
        }
        //Use first row/col as markers  if one cell 
        // is 0 then mark its first row and col=0
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][j] == 0) {
                    mat[0][j] = 0;
                    mat[i][0] = 0;
                }
            }
        }
        //if first row or col=0 then that cell
        // which corresponds tp both is zero
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][0] == 0 || mat[0][j] == 0)
                    mat[i][j] = 0;
            }
        }
        // if first row= true then whole row=0
        if (firstRow) {
            for (int j = 0; j < n; j++) {
                mat[0][j] = 0;
            }
        }
        // if first col= true then whole row=0
        if (firstCol) {
            for (int i = 0; i < m; i++) {
                mat[i][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        int mat[][]={
                {1,2,0},
                {4,5,6},
                {7,8,9}
        };
        Optimal(mat);
        for (int i = 0; i < mat.length ; i++) {
            for (int j = 0; j <mat[0].length ; j++) {
                System.out.print(mat[i][j]+"\t");
            }
            System.out.println();
        }
    }

}
