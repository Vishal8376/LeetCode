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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length == 0)
            return null;
        
        return helper(preorder , inorder , 0 , preorder.length - 1, 0 , inorder.length - 1);
    }

    public TreeNode helper(int[] preorder , int[] inorder , int preStart , int preEnd , int inStart , int inEnd){
        if(preStart > preEnd || inStart > inEnd)
            return null;
        
        TreeNode root = new TreeNode(preorder[preStart]);

        int index = inStart;
        for(int i = index ; i <= inEnd; i++)
            if(inorder[i] == preorder[preStart])
                break;
            else
                index++;
        
        int left = index - inStart;
        root.left = helper(preorder , inorder , preStart + 1, preStart + left , inStart , index - 1);

        root.right = helper(preorder, inorder , preStart + left + 1 , preEnd , index + 1, inEnd);

        return root;
    }
}