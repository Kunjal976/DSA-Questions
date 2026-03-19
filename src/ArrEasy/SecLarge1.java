package ArrEasy;

//tc O(n)+O(n)+O(1)  =O(2n) ~O(n)
//sc O(1)
public class SecLarge1 {
    public static int findSecLarge(int ar[]){
        int n=ar.length;
        int seclarge=-1;
        int largest=ar[0];
        for(int i=1;i<n;i++){   // loops+comparision+assignment
            if(largest<ar[i]){     //o(n)
                largest=ar[i];
            }
        }
        for (int i = 1; i <n ; i++) {
            if(seclarge<ar[i] && ar[i]<largest){   // two comparisons O(n)
                seclarge=ar[i];  //assignment O(1)
            }
        }
        return seclarge;
    }

    public static void main(String[] args) {
        int ar[]={5,4,7,3,2,1,5};
        System.out.println(findSecLarge(ar));
    }
}
