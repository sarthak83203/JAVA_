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
    public int minDepth(TreeNode root) {

        //========= Livspace,Bloomberg,Meta,TCS,Google,Amazon OA Question=========//


        //MIn me left agar null he to go to right
        //MAX me null he to vo directly ignore karta he null ko and takes maximum
        if(root==null){
            return 0;
        }
        if(root.left==null){
            return minDepth(root.right)+1;
        }
        if(root.right==null){
            return minDepth(root.left)+1;
        }

        int lf=minDepth(root.left);
        int rf=minDepth(root.right);

        return Math.min(lf,rf)+1;
        
    }
}