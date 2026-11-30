package trees;


//https://leetcode.com/problems/cousins-in-binary-tree/

public class CousinsInBT {
    public static void main(String [] args){

    }
    public static boolean isCousins(TreeNode root, int x, int y) {
        return helper(root, x, y);
    }
    public static boolean helper(TreeNode root, int x, int y){
        int depthX = depth(root, x, 0);
        int depthY = depth(root, y, 0);
        return depthX == depthY && !parent(root, x, y);
    }
    public static boolean parent(TreeNode root, int x, int y){
        if(root == null){
            return false;
        }
        if((root.left != null && root.right != null) && ((root.left.val == x && root.right.val == y) || (root.left.val == y && root.right.val == x))){
            return true;
        }
        return parent(root.left, x, y) || parent(root.right, x, y);
    }
    public static int depth(TreeNode root, int target, int depth){
        if(root == null){
            return -1;
        }
        if(root.val == target){
            return depth;
        }
        int left = depth(root.left, target, depth + 1);
        if(left != -1){
            return left;
        }
        return depth(root.right, target, depth + 1);
    }
}
