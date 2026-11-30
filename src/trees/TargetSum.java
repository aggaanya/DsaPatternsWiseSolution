package trees;

//https://leetcode.com/problems/root-equals-sum-of-children/description/

public class TargetSum {
    public static void main(String [] args){

    }
    public static boolean helper(TreeNode root){
        int target = root.val;
        return target == (root.left.val + root.right.val);
    }
}
