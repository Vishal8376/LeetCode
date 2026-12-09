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
    public boolean isCousins(TreeNode root, int x, int y) {
        if (root == null) return false;
        
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null) {
                    map.put(curr.left.val, curr.val);
                    q.offer(curr.left);
                }
                if (curr.right != null) {
                    map.put(curr.right.val, curr.val);
                    q.offer(curr.right);
                }
            }

            if (map.containsKey(x) && map.containsKey(y)) {
                return !map.get(x).equals(map.get(y));
            }
            
            if (map.containsKey(x) || map.containsKey(y)) {
                return false;
            }
        }

        return false;
    }
}
