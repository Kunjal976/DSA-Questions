package ArrMedium;
//print the sub array
public class MaximumSubArrayFllwUp {
        public static void OptimAL(int ar[]) {
            int n = ar.length;
            long mx = Long.MIN_VALUE;
            long sum = 0;
            int start=0;
            int ansStart=-1,ansEnd=-1;
            for (int i = 0; i < n; i++) {
                if (sum == 0) {
                    start = i;
                }

                sum += ar[i];

                if (sum > mx) {
                    mx = sum;

                    ansStart = start;
                    ansEnd = i;
                }

                if (sum < 0)
                    sum = 0;
            }

                System.out.println("Maximum Sum = " + mx);
                System.out.println("Start Index = " + ansStart);
                System.out.println("End Index = " + ansEnd);

                System.out.print("Subarray = [ ");
                for (int i = ansStart; i <= ansEnd; i++) {
                    System.out.print(ar[i] + " ");
                }
                System.out.println("]");


        }
        public static void main(String[] args) {
            int ar[]={-1,1,2,-3,4,-2,0};
            OptimAL(ar);
        }
    }

