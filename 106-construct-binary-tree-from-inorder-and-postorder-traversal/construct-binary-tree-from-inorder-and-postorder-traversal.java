class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return helper(inorder, postorder, 0, postorder.length - 1, 0, inorder.length - 1);
    }

    public TreeNode helper(int[] inorder, int[] postorder, int postStart, int postEnd, int inStart, int inEnd) {
        if (inStart > inEnd || postStart > postEnd) {
            return null;
        }

        TreeNode root = new TreeNode(postorder[postEnd]);

        int index = inStart;
        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == root.val) {
                index = i;
                break;
            }
        }

        int leftSize = index - inStart;

        root.left = helper(inorder, postorder, postStart, postStart + leftSize - 1, inStart, index - 1);
        root.right = helper(inorder, postorder, postStart + leftSize, postEnd - 1, index + 1, inEnd);

        return root;
    }
}
