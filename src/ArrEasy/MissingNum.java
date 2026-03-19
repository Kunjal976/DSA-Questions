package ArrEasy;

// tc =O(n*n)
//sc=O(1)
public class MissingNum {
    public static  int findMissingNum(int ar[]){
          for(int i=1;i<=ar.length;i++){
              int flag=0;
              for (int j = 0; j <ar.length ; j++) {
                  if(ar[j]==i){
                      flag=1;
                      break;
                  }
              }
              if(flag==0){
                  return i;
              }
          }
          return -1;

    }
    public static void main(String[] args) {

        int arr[]={1,0,2};
        int ans=findMissingNum(arr);
        System.out.println(ans);
    }

}
