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
    boolean answer;
    public boolean isSameTree(TreeNode p, TreeNode q) {
      return bfs(p,q);     
    }
    private boolean bfs(TreeNode p, TreeNode q){
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        Deque<TreeNode> pqueue = new ArrayDeque<>();
        Deque<TreeNode> qqueue = new ArrayDeque<>();

        pqueue.add(p);
        qqueue.add(q);
        while(!pqueue.isEmpty()&&!qqueue.isEmpty()){
            TreeNode cp = pqueue.poll();
            TreeNode cq = qqueue.poll();
            // 1. 값 비교 (.val)
            if (cp.val != cq.val) return false;

            // 2. 왼쪽 자식 유무(구조) 비교 후 둘 다 있으면 추가
            if ((cp.left == null) != (cq.left == null)) return false;
            if (cp.left != null) {
                pqueue.offer(cp.left);
                qqueue.offer(cq.left);
            }

            // 3. 오른쪽 자식 유무(구조) 비교 후 둘 다 있으면 추가
            if ((cp.right == null) != (cq.right == null)) return false;
            if (cp.right != null) {
                pqueue.offer(cp.right);
                qqueue.offer(cq.right);
            }
        }
        return true;
    }
}
