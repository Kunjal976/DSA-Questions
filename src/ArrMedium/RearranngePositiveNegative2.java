package ArrMedium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class RearranngePositiveNegative2 {
    public static ArrayList<Integer> Optimal(ArrayList<Integer>A){
        int n=A.size();
        // introducing a list ans with every element=0 initially
        ArrayList<Integer> ans= new ArrayList<>(Collections.nCopies(n,0));
        int positiveIndex=0,negativeIndex=1;
        for (int i = 0; i <n ; i++) {
            if(A.get(i)<0){
                ans.set(negativeIndex,A.get(i));
                negativeIndex+=2;
            }
            else{
                ans.set(positiveIndex,A.get(i));
                positiveIndex+=2;
            }
        }
        return ans;
    }
        public static void main(String args[]) {

            Scanner sc = new Scanner(System.in);
            ArrayList<Integer> P = new ArrayList<>();
            System.out.println("Enter length of ArrarList:");
            int n = sc.nextInt();
            System.out.println("Enter " + n + " elements");
            for (int i = 0; i < n; i++) {
                P.add(sc.nextInt());
            }
            ArrayList<Integer> ans = Optimal(P);
            System.out.println("Rearranged list" + ans);


    }
}
