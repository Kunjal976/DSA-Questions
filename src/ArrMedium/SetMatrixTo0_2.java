//tc=O(2*m*n)
//sc=O(m)+O(n)
package ArrMedium;
public class SetMatrixTo0_2 {
    public static void Better(int mat[][]){
        int m=mat.length;
        int n=mat[0].length;
        if(mat==null||mat.length==0)
            return;
        boolean row[]=new boolean[m];
        boolean col[]=new boolean[n];
        // mark the rows and cols  true that needed to be 0
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                   if(mat[i][j]==0){
                       row[i]=true;
                       col[j]=true;
                   }
            }
        }
        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                if(row[i]||col[j]){
                    mat[i][j]=0;
                }
            }
        }
    }

    public static void main(String[] args) {
        int mat[][]={
                {1,1,1},
                {2,0,3},
                {1,6,7}
        };
        Better(mat);
        for (int i = 0; i <mat.length ; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j]+"\t");
            }
            System.out.println();

        }
    }
}
