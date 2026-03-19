package ArrEasy;

public class MissingNum4 {
    public static int MostOptimalSolution(int ar[]){
          int XOR1=0; // xor the no. of elements
          for(int i=1;i<=ar.length+1;i++){
              XOR1= XOR1^i;
          }
          int xor2=0; //xor the elements in array
          for (int i = 0; i < ar.length; i++) {
            xor2=xor2^ar[i];
        }
          return XOR1^xor2;

    }

    public static void main(String[] args) {
        int ar[]={1,2,4,5};
        System.out.println(MostOptimalSolution(ar));
    }
}
