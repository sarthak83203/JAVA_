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

    //========= Amazon,Google OA Questions============//

    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int max=Integer.MIN_VALUE;
        int index=-1;
        int count=0;
        while(!q.isEmpty()){
            int size=q.size();//size will chnage according
            int sum=0;
            
            
            for(int i=0;i<size;i++){//agar size 2 he to two times iterate hoga
                TreeNode curr=q.remove();
                sum+=curr.val;
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
                

            }
            count++;
            if(sum>max){
                max=sum;
                index=count;

            }
        }
        return index;
        
    }
}