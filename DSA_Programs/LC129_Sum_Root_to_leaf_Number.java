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

      //============ Lime,Meta,Visa,Oracle,Google OA Questions==========//

    public int sumNumbers(TreeNode root) {
        return dfs(root,0);
        
    }
    public static int dfs(TreeNode root,int pathSum){
        if(root==null){
            return 0;
        }
        pathSum=pathSum*10+root.val;
        if(root.left==null && root.right==null){
            return pathSum;
        }
        //ye left and right ko add karega 
        return dfs(root.left,pathSum)+dfs(root.right,pathSum);

    }
}