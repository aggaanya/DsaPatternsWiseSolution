package patterns.arrays.TwoPointers.TrappingWater;

//https://leetcode.com/problems/trapping-rain-water/description/

public class TrappingRainWater {
    public static void main(String [] args){

    }
    public static int helper(int [] height){
        int [] leftMax = new int[height.length];
        leftMax[0] = height[0];
        for(int i = 1; i < height.length; i++){
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }
        int [] rightMax = new int[height.length];
        rightMax[height.length - 1] = height[height.length - 1];
        for(int i = height.length - 2; i >= 0; i--){
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        int [] capacity = new int [height.length];
        int ans = 0;
        for(int i = 0; i < capacity.length; i++){
            capacity[i] = Math.min(leftMax[i], rightMax[i]) - height[i];
            ans += capacity[i];
        }
        return ans;
    }
}
