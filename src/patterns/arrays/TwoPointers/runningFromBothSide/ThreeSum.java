package patterns.arrays.TwoPointers.runningFromBothSide;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String [] args){

    }
    public static List<List<Integer>> helper(int [] arr){
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        int i = 0;
        while(i < arr.length - 2){
            while(i > 0 && arr[i] == arr[i - 1]){
                i++;
                continue;
            }
            int j = i + 1, k = arr.length - 1;
            int sum;
            while(j < k){
                sum = arr[i] + arr[j] + arr[k];
                if(sum == 0){
                    List<Integer> pair = new ArrayList<>();
                    pair.add(arr[i]);
                    pair.add(arr[j]);
                    pair.add(arr[k]);
                    while(j < k && arr[j] == arr[j + 1]){
                        j++;
                    }
                    while(k > j && arr[k] == arr[k - 1]){
                        k--;
                    }
                    j++;
                    k--;
                    ans.add(pair);
                }
                else if(sum > 0){
                    k--;
                }
                else{
                    j++;
                }
            }
            i++;
        }
        return ans;
    }
}
