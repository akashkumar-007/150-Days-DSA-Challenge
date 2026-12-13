/*
Leetcode 863: All Nodes Distance K in Binary Tree
class Solution {
    Map<TreeNode, TreeNode> parent = new HashMap<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        findParent(root, null);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);

        int distance = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            if (distance == k) {
                List<Integer> ans = new ArrayList<>();

                while (!q.isEmpty()) {
                    ans.add(q.poll().val);
                }

                return ans;
            }

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                if (curr.left != null && visited.add(curr.left)) {
                    q.offer(curr.left);
                }

                if (curr.right != null && visited.add(curr.right)) {
                    q.offer(curr.right);
                }
                TreeNode p = parent.get(curr);
                if (p != null && visited.add(p)) {
                    q.offer(p);
                }
            }

            distance++;
        }

        return new ArrayList<>();
    }
    private void findParent(TreeNode node, TreeNode par) {
        if (node == null) return;
        parent.put(node, par);

           findParent(node.left, node);
          findParent(node.right, node);
    }
}
*/
