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

public class Solution {
    List<Integer> res = new ArrayList<>();
    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return res;
    }

    private void dfs(TreeNode root, int depth) {
        if(root == null) return;

        // add the rightmost for each depth.
        if(res.size() == depth) res.add(root.val);
        
        // only the rightmost will be added
        // if rightmost not available, then the left of it.
        dfs(root.right, depth + 1);
        dfs(root.left, depth + 1);
    }
}
