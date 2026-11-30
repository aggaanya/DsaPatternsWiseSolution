package patterns.arrays.TwoPointers.runningFromBothSide;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/4sum/


public class FourSum {
    public static void main(String [] args){}

    public static List<List<Integer>> helper(int [] nums, int target){
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int a = 0;
        while(a <= nums.length - 4){
            if(a > 0 && nums[a] == nums[a - 1]){
                a++;
                continue;
            }
            int b = a + 1;
            while(b <= nums.length - 3){
                if(b > a && nums[b] == nums[b - 1]){
                    b++;
                    continue;
                }
                int c = b + 1, d = nums.length - 1;
                while(c < d){
                    long sum = (long)nums[a] + (long)nums[b] + (long)nums[c] + (long)nums[d];
                    if(sum == target){
                        List<Integer> pair = new ArrayList<>();
                        pair.add(nums[a]);
                        pair.add(nums[b]);
                        pair.add(nums[c]);
                        pair.add(nums[d]);
                        ans.add(pair);
                        while(c < d && nums[c] == nums[c + 1]){
                            c++;
                        }
                        while(c <  d && nums[d] == nums[d - 1]){
                            d--;
                        }
                        c++;
                        d--;
                    }
                    else if(sum > target){
                        d--;
                    }
                    else{
                        c++;
                    }
                }
                b++;
            }
            a++;
        }
        return ans;
    }

    //this is the brut force, weare creating all the quad
    public static List<List<Integer>> brutForce(int [] nums, int target){
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            for(int j = i + 1; j < nums.length; j++){
                if(j > i && nums[j] == nums[j - 1]){
                    continue;
                }
                for(int k = j + 1; k < nums.length; k++){
                    if(k > j && nums[k - 1] == nums[k]){
                        continue;
                    }
                    long sum = 0;
                    for(int l = k + 1; l < nums.length; l++){
                        if(l > k && nums[l] == nums[ l - 1]){
                            continue;
                        }
                        sum = (long)nums[i]+ (long)nums[j] + (long)nums[k] + (long)nums[l];
                        if(sum == target){
                            List<Integer> pair = new ArrayList<>();
                            pair.add(nums[i]);
                            pair.add(nums[j]);
                            pair.add(nums[k]);
                            pair.add(nums[l]);
                            ans.add(pair);
                        }
                    }
                }
            }
        }
        return ans;
    }
}
