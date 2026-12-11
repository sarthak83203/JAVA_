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
import java.util.*;
class Solution {
    public int countNodes(TreeNode root) {

        //======== Dunzo,Adobe,Google,Bloomberg,Amazon OA Questions===========//

        //TC=>O(log^2n) log square n
         if(root==null){
            return 0;
         }
        //  int lc=countNodes(root.left);
        //  int rc=countNodes(root.right);
        //  return lc+rc+1;
        //Already Complete Binary Tree Diya he
        TreeNode left=root;
        TreeNode right=root;
        int lh=0;
        int rh=0;

        while(left!=null){
            lh++;
            left=left.left;

        }
        while(right!=null){
            rh++;
            right=right.right;

        }
        if(lh==rh){
            return (int)Math.pow(2,lh)-1;
        }
        //if it is not perfect then we will go for recursion
        return 1+countNodes(root.left)+countNodes(root.right);
        
    }
}