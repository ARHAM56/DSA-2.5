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
    int count;
    int ans;

    public int kthSmallest(TreeNode root, int k) {

        count=0;
        ans =-1;

        move(root , k);
        return ans;
        
        
    }

    void move(TreeNode root , int k)
    {
        
        if(root == null)
        {
            return;
        }



        move(root.left , k);
        
        
        count++;

        if(count == k)
        {
            ans= root.val;
            return ;
            
        }
        move(root.right , k);




    }
}