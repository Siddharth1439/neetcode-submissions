class Solution {
    int preIndex = 0;
    Map<Integer, Integer> inorderMap = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // Store value -> index for O(1) root lookups in inorder
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return helper(preorder, 0, inorder.length - 1);
    }

    private TreeNode helper(int[] preorder, int inStart, int inEnd) {
        // Base case: no elements left to construct this subtree
        if (inStart > inEnd) return null;

        // 1. Pick current root from preorder and move pointer forward
        int rootVal = preorder[preIndex++];
        TreeNode root = new TreeNode(rootVal);

        // 2. Find where this root splits the inorder array
        int inIndex = inorderMap.get(rootVal);

        // 3. Build left subtree first (because preorder goes Root -> Left -> Right)
        root.left = helper(preorder, inStart, inIndex - 1);
        root.right = helper(preorder, inIndex + 1, inEnd);

        return root;
    }
}
