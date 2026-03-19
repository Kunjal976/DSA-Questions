//tc=O(m*n)
//sc=O(1) as result vector  is a part of the
// output,so its not counted as a part of extra space

package ArrMedium;
import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static List Brute(int mat[][]){
        List result=new ArrayList<>();

        int top=0; int bottom=mat.length-1;
        int left=0; int right=mat[0].length-1;

        int n= mat.length;
        int m=mat[0].length;

        int totalelements=0;

        while(totalelements < n*m  ){
            for(int i=left;i<=right && totalelements <n*m;i++){
                result.add(mat[top][i]);
                totalelements++;
            }
            top++;

            for(int j=top;j<=bottom &&totalelements <n*m;j++){
                result.add(mat[j][right]);
                totalelements++;
            }
            right--;


            for(int i=right;i>=left && totalelements <n*m;i--){
             result.add(mat[bottom][i]);
                totalelements++;
            }
            bottom--;

            for (int j = bottom; j >= top && totalelements <n*m; j--) {
                result.add(mat[j][left]);
                totalelements++;
            }
            left++;
        }
        return result;
    }

    public static void main(String args[]){
      int mat[][]={
              { 1,  2,  3,  4 },
              { 5,  6,  7,  8 },
              { 9, 10, 11, 12 },
              { 13,14, 15, 16 }
      };
        for (int i = 0; i < mat.length ; i++) {
            for (int j = 0; j <mat[0].length ; j++) {
                System.out.print(mat[i][j] +"\t");
            }
            System.out.println();
        }
      List a=Brute(mat);
        System.out.println("after operating");
        System.out.println(a);
    }
}
