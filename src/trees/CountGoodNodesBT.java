package trees;

public class CountGoodNodesBT {
    public static void main(String [] args){}
    public static int goodNodes(TreeNode root){
        int max = Integer.MIN_VALUE;
        return helper(root, max);
    }
    public static int helper(TreeNode root, int max){
        if(root == null){
            return 0;
        }
        max = Math.max(max, root.val);
        int left;
        int right;
        if(max <= root.val){
            left = 1 + helper(root.right, max);
        }
        else{
            left = helper(root.right, max);
        }
        right = helper(root.left, max);
        return left + right;
    }
}
