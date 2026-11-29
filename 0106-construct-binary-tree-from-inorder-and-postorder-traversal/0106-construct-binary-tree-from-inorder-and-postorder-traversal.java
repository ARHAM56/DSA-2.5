class Solution {
    public TreeNode constructor(int[] A, int si, int se,
                                int[] B, int qi, int qe) {

        if (si > se || qi > qe) {
            return null;
        }

        // Root comes from POSTORDER (B), not A
        TreeNode root = new TreeNode(B[qe]);

        int index = -1;

        // Search in INORDER (A)
        for (int i = si; i <= se; i++) {
            if (A[i] == root.val) {
                index = i;
                break;
            }
        }

        int lc = index - si;

        root.left = constructor(
                A,
                si,
                index - 1,
                B,
                qi,
                qi + lc - 1
        );

        root.right = constructor(
                A,
                index + 1,
                se,
                B,
                qi + lc,
                qe - 1
        );

        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
         return constructor(
                inorder,
                0,
                inorder.length - 1,
                postorder,
                0,
                postorder.length - 1
        );

        
    }
}