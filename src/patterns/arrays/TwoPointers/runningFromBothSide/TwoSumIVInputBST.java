package patterns.arrays.TwoPointers.runningFromBothSide;

public class TwoSumIVInputBST {
    public  static void main(String [] args){

    }
    public static boolean findTarget(TreeNode root, int k) {
        int [] nums = new int[count(root)];
        idx = 0;
        fill(nums, root);
        return helper(root, nums, k);
    }
    public static boolean helper(TreeNode root, int [] nums, int k){
        int start = 0, end = nums.length - 1;
        while(start < end){
            if(nums[start] + nums[end] < k){
                start++;
            }
            else if(nums[start] + nums[end] > k){
                end--;
            }
            else{
                return true;
            }
        }
        return false;
    }
    static int idx = 0;
    public static void fill(int [] nums, TreeNode root){
        if(root == null){
            return;
        }
        fill(nums, root.left);
        nums[idx++] = root.val;
        fill(nums, root.right);
    }
    public static int count(TreeNode root){
        if(root == null){
            return 0;
        }
        if(root.left == null && root.right == null){
            return 1;
        }
        int left = count(root.left);
        int right = count(root.right);
        return 1 + left + right;
    }
}
