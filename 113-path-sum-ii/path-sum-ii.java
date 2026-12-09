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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        helper(root, res, targetSum, new ArrayList<>());
        return res;
    }

    public void helper(TreeNode root, List<List<Integer>> res, int sum, List<Integer> list) {
        if (root == null) return;

        list.add(root.val);

        if (root.left == null && root.right == null && sum == root.val) {
            res.add(new ArrayList<>(list));
        } else {
            helper(root.left, res, sum - root.val, list);
            helper(root.right, res, sum - root.val, list);
        }

        list.remove(list.size() - 1);
    }
}