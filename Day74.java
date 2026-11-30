/*

class Solution {

    public boolean pathSum(TreeNode root, int sum, int curr) {

        if (root == null)
            return false;

        if (root.left == null && root.right == null)
            return (curr + root.val) == sum;

        boolean l = pathSum(root.left, sum, curr + root.val);
        boolean r = pathSum(root.right, sum, curr + root.val);

        return l || r;
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return pathSum(root, targetSum, 0);
    }
}
*/
