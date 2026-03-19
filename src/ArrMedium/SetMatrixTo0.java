//tc=O(m*n * (m+n) )
// sc= O(1)

package ArrMedium;
import java.util.*;
public class SetMatrixTo0 {
    public static void setRowColTo0(int ar[][]) {
        int m = ar.length;
        int n = ar[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (ar[i][j] == 0) {
                    //if cell is zero make entire row as -1
                    for (int c = 0; c < n; c++) {
                        if (ar[i][c] != 0)
                            ar[i][c] = -1;
                    }
                    // make entire col as -1
                    for (int r = 0; r < m; r++) {
                        if (ar[r][j] != 0)
                            ar[r][j] = -1;
                    }
                }
            }
        }
        for(int i=0;i<m;i++){
            for (int j = 0; j < n; j++) {
                if(ar[i][j]==-1)
                    ar[i][j]=0;
            }
        }

    }

        public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
            System.out.println("enter rows and cols");
           int m= sc.nextInt();
           int n=sc.nextInt();
           int mat[][]=new int[m][n];
            System.out.println("enter elements under matrix");
           for(int i=0;i<m;i++){
               for(int j=0;j<n;j++){
                   mat[i][j]= sc.nextInt();
               }
           }
           setRowColTo0(mat);

            for (int i = 0; i <m ; i++) {
                for (int j = 0; j <n ; j++) {
                    System.out.print(mat[i][j] +" ");
                }
                System.out.println();
            }
    }
}
