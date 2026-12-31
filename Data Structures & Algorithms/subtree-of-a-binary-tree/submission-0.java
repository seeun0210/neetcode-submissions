/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;

        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode current = q.poll();
            if (isSubTree(current, subRoot)) {
                return true;
            }
            if (current.left != null) q.offer(current.left);
            if (current.right != null) q.offer(current.right);
        }
        return false;
    }
    private boolean isSubTree(TreeNode root, TreeNode sub) {
        if (root == null && sub == null)
            return true;
        if (root == null || sub == null || root.val != sub.val)
            return false;

        Deque<TreeNode> rootQ = new ArrayDeque<>();
        Deque<TreeNode> subQ = new ArrayDeque<>();
        rootQ.offer(root);
        subQ.offer(sub);

        while (!rootQ.isEmpty() && !subQ.isEmpty()) {
            TreeNode currentRNode = rootQ.poll();
            TreeNode currentSNode = subQ.poll();

            if (currentRNode.val != currentSNode.val)
                return false;

            if ((currentRNode.left == null) != (currentSNode.left == null))
                return false;
            if (currentRNode.left != null) {
                rootQ.offer(currentRNode.left);
                subQ.offer(currentSNode.left);
            }

            if ((currentRNode.right == null) != (currentSNode.right == null))
                return false;
            if (currentRNode.right != null) {
                rootQ.offer(currentRNode.right);
                subQ.offer(currentSNode.right);
            }
        }
        return true; // 끝까지 다른 곳이 없었으므로 일치!
    }
}