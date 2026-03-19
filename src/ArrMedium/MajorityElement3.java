package ArrMedium;

public class MajorityElement3 {
    public static int BestOptimalSolution(int ar[]){
        int n=ar.length;
        int count=0;
        int element=0;

        //Applying Moore's Voting Algorithm
        for (int i = 0; i <n ; i++) {
            if(count==0){
                element= ar[i];
                count=1;
            }
            else if (element==ar[i]) {
                count++;
            }
            else{
                count--;
            }
        }
        //checking if the stored element
        // is the majority element at real;
         int count1=0;
        for (int i = 0; i <n ; i++) {
            if(ar[i]==element)
                count1++;
        }

        if(count1 >n/2){
            return element;
        }
    return -1;
    }
    public static void main(String[] args) {
        int ar[]={1,1,1,2,2};

        System.out.println(BestOptimalSolution(ar));
    }
}
