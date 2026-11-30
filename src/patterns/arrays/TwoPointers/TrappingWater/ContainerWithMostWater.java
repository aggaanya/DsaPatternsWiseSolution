package patterns.arrays.TwoPointers.TrappingWater;

public class ContainerWithMostWater {
    public static void main(String [] args){

    }
    public static int maxArea(int[] height) {
        int start = 0, end = height.length - 1, ans = Integer.MIN_VALUE;
        while(start < end){
            int breadth = Math.min(height[start], height[end]);
            int length = end - start;
            int area = breadth * length;
            ans = Math.max(ans, area);
            if(height[start] <= height[end]){
                start++;
            }
            else{
                end--;
            }
        }
        return ans;
    }
}
