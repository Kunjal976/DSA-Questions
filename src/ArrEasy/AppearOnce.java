package ArrEasy;

// tc= O(n*n)
public class AppearOnce {
    public static int findAppearanceOne(int ar[]) {
        int n = ar.length;
        for (int i = 0; i < n; i++) {
            int num = ar[i];
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (ar[j] == num) {
                    count++;
                }
            }
            if (count == 1) {
                return num;
            }
        }
        return -1;
    }

     public static   void main(String args[]){
      int ar[]={2,5,3,5,2};
         System.out.println(findAppearanceOne(ar));
        }

}
