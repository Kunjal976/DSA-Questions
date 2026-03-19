//tc=O(n*n)
//sc=O(1)
package ArrHard;
public class CountInversion {
      public  static int Brute(int ar[]){
          int n =ar.length;
          int count =0;
          for (int i = 0; i <n ; i++) {
              for (int j = i+1; j <n ; j++) {
                  if(ar[i]>ar[j]){
                      count+=1;
                  }
              }
          }
          return count;
      }
      public static void main(String ars[]){
          int ar[]={4,1,5,2,3};
          System.out.println(Brute(ar));
      }
}
