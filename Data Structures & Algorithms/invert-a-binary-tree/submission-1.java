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
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return null;
        return bfs(root);
    }

    private TreeNode bfs(TreeNode root){
        TreeNode head = root;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(head);

        //탐색할게 없을때까지
        while(!q.isEmpty()){
            TreeNode current = q.poll();
            // if(current.left==null||current.right==null)continue;

            //swaping
            TreeNode temp = current.left;
            current.left = current.right;
            current.right = temp;
            //다음 탐색
            if(current.left!=null){
                q.offer(current.left);
            }
            if(current.right!=null){
                q.offer(current.right);
            }
        }
        return root;
    }
}
