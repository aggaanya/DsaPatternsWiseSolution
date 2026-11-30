package trees;

public class SumOfNodesWithEvenValuedGrandparent {
    public static void main(String [] args){}
    public static int sumEvenGrandparent(TreeNode root) {
        return helper(root);
    }

    public static int helper(TreeNode root){
        int sum = 0;
        if(root == null){
            return 0;
        }
        if(root.val % 2 == 0){
            if(root.left != null && root.left.left != null){
                sum += root.left.left.val;
            }
            if(root.left != null && root.left.right != null){
                sum += root.left.right.val;
            }
            if(root.right != null && root.right.right != null){
                sum += root.right.right.val ;
            }
            if(root.right != null && root.right.left != null){
                sum += root.right.left.val;
            }
        }
        int left = helper(root.left);
        int right = helper(root.right);
        return sum + left + right;
    }
}
