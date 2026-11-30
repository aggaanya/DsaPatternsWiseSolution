package patterns.arrays.TwoPointers.runningFromBothSide;

import java.util.Arrays;

public class ThreeSumWithMultiplicity {
    public static void main(String [] args){

    }
    public static int helper(int [] nums, int target){
        Arrays.sort(nums);
        int mod = 100000007;
        int i = 0;
        long ans = 0;
        while(i <= nums.length - 3){
            int j = i + 1, k = nums.length - 1;
            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum == target){
                    if(nums[j] != nums[k]){
                        int leftVal = nums[j];
                        int leftCount = 0;
                        int rightVal = nums[k];
                        int rightCount = 0;
                        while(j <= k && nums[j] == leftVal){
                            leftCount++;
                            j++;
                        }
                        while(k >= j && rightVal == nums[k]){
                            rightCount++;
                            k--;
                        }
                        ans += (long) rightCount * leftCount;
                    }
                    else{
                        int count = (k - j + 1);
                        ans += (long)count * (count - 1) / 2;
                        break;
                    }
                }
                else if(sum < target){
                    j++;
                }
                else{
                    k--;
                }
            }
            i++;
        }
        return (int)ans % mod;
    }
}
