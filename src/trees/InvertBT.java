package trees;

//https://leetcode.com/problems/invert-binary-tree/description/

public class InvertBT {
    public static TreeNode invertTree(TreeNode root) {
        return helper(root);
    }
    public static  TreeNode helper(TreeNode root){
        if(root == null){
            return null;
        }
        if(root.left == null && root.right == null){
            return root;
        }
        TreeNode parent = root;
        TreeNode left = helper(root.left);
        TreeNode right = helper(root.right);
        parent.left = right;
        parent.right = left;
        return parent;
    }
}
