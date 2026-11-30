package trees;

//https://leetcode.com/problems/sum-of-left-leaves/

public class SumLeftLeaves {
    public static int helper(TreeNode root, char label){
        if(root == null){
            return 0;
        }
        if(root.left == null && root.right == null){
            if(label == 'l'){
                 return root.val;
            }
            else{
                return 0;
            }
        }
        int left = helper(root.left, 'l');
        int right = helper(root.right, 'r');
        return left + right;
    }
}
