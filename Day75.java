/*

Leetcode Problem 1448: Count Good Nodes in Binary Tree

class Solution {
    int count = 0;
    public int goodNodes(TreeNode root) {
        dfs(root, root.val);
        return count;
    }

    public void dfs(TreeNode root, int maxVal) {
          if (root == null) {
            return;
             }


        if(root.val >= maxVal) {
              count++;
             maxVal = root.val;
         }
          dfs(root.left,maxVal);
        dfs( root.right, maxVal);
    }
}

*/