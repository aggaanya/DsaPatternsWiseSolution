package patterns.arrays.TwoPointers.runningFromBothSide;

//https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/description/

import java.util.Arrays;

public class NoSubsequencesThatSatisfyGivenSumCondition {
    public static void main(String [] args){}
    public static int helper(int [] nums, int target){
        Arrays.sort(nums);
        int [] power = new int[nums.length];
        power[0] = 1;
        for(int i = 1; i < power.length; i++){
            power[i] = power[i - 1]  * 2;
        }
        int start = 0, end = nums.length - 1, ans = 0;
        while(start <= end){
            if(nums[start] + nums[end] <= target) {
                ans += power[end - start];
                start++;
            }
            else{
                end--;
            }
        }
        return ans;
    }
}
