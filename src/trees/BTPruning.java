package trees;

public class BTPruning {
    public static void main(String [] args){

    }
    public static TreeNode helper(TreeNode root){
        if(root == null){
            return null;
        }
        TreeNode left = helper(root.left);
        TreeNode right = helper(root.right);
        if(left == null){
            root.left = null;
        }
        if(right == null){
            root.right = null;
        }
        if(root.val == 0 && root.right == null && root.left == null){
            return null;
        }
        return root;
    }
    public static TreeNode pruneTree(TreeNode root){
        if(root == null){
            return null;
        }
        boolean left = isPresent(root.left);
        boolean right = isPresent(root.right);
        if(!left){
            root.left = null;
        }
        if(!right){
            root.right = null;
        }
        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);
        if(root.val == 0 && root.left == null && root.right == null){
            return null;
        }
        return root;
    }
    public static boolean isPresent(TreeNode root){
        if(root == null){
            return false;
        }
        if(root.val == 1){
            return true;
        }
        else{
            return isPresent(root.left) || isPresent(root.right);
        }
    }
}
