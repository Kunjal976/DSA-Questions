
//tc=O(n*n)
//sc=O(n)
package ArrHard;
import java.util.*;
public class Overlap {
    public static List<List<Integer>> Brute(int[][] intervals){
        // sort intervals based on starting point if
        // here a,b are like {2,6} and {1,3}
        //b<a then a  comes after


        Arrays.sort(intervals,(a,b) -> a[0]-b[0]);

        List<List<Integer>> ans=new ArrayList<>();
        int n= intervals.length;
        int i=0;

        while(i<n){
            int start=intervals[i][0];
            int end=intervals[i][1];
            int j=i+1;

            //check all overlapping intervals
            while(j<n && intervals[j][0]<=end){
                end=Math.max(end,intervals[j][1]);
                j++;
            }    // {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
                //add merged interval to result
            ans.add(Arrays.asList(start,end));

            //Move to next non-overlapping interval

            i=j;
        }
        return ans;
    }
        public static void main(String[] args) {

            int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
            List<List<Integer>> result = Brute(intervals);
            for (List<Integer> interval : result) {
                System.out.print(interval + " ");
            }
        }
}
