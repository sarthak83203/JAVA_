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
    public List<List<Integer>> levelOrder(TreeNode root) {
        //TC=>O(n)
        //========== Microsoft,FaceBook,Adobe OA Questions=========//

        Queue<TreeNode> q=new LinkedList<>();
        List<List<Integer>> a=new ArrayList<>();
        if(root==null){
            return a;
        }
        q.add(root);
        while(!q.isEmpty()){
            ArrayList<Integer> list=new ArrayList<>();
            int size=q.size();//abhi 9 and 20 ke liye size fix hoga that is 2
            for(int i=0;i<size;i++){//kyuki mereko dono node ke left and right ko dekhna he
                TreeNode curr=q.remove();
                list.add(curr.val);
            
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);

            }

            }
            

        a.add(list);
        }
        return a;
        
    }
}