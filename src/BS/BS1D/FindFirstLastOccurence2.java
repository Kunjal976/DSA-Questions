//tc=O(logn)
//sc=O(1) because we are storing and returning
// result and also space of result is 2(a const )

package BS.BS1D;
public class FindFirstLastOccurence2 {
    public static int[] giveAns(int ar[],int target){
    int[] result = {-1, -1};

    result[0] = findFirst(ar, target);
    result[1] = findLast(ar, target);

        return result;
}

// Binary search for first occurrence
private static int findFirst(int[] ar, int target) {
    int left = 0, right = ar.length - 1;
    int ans = -1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (ar[mid] == target) {
            ans = mid;
            right = mid - 1;   // move left
        } else if (ar[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    return ans;
}

// Binary search for last occurrence
private static  int findLast(int[] ar, int target) {
    int left = 0, right = ar.length - 1;
    int ans = -1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (ar[mid] == target) {
            ans = mid;
            left = mid + 1;   // move right
        } else if (ar[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    return ans;
}

    public static void main(String[] args) {
        int ar[]={1,2,3,3,4,5};
        int k[]=giveAns(ar,3);
        System.out.println(k[0]+" "+k[1] );
    }

}
