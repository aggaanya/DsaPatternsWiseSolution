package trees;


//https://leetcode.com/problems/evaluate-boolean-binary-tree/

public class EvaluateBooleanBT {
    public static boolean evaluateTree(TreeNode root) {
        return helper(root);
    }
    public static boolean TrueFalse(TreeNode root){
        if(root.left == null && root.right == null){
            return root.val == 1;
        }
        return false;
    }
    public static boolean helper(TreeNode root){
        TreeNode parent = root;
        if(parent == null){
            return false;
        }
        boolean left = helper(root.left);
        boolean right = helper(root.right);
        if(parent.val == 2){
            return left || right;
        }
        else if (parent.val == 3) {
            return left && right;
        }
        else{
            return TrueFalse(parent);
        }
    }
}
