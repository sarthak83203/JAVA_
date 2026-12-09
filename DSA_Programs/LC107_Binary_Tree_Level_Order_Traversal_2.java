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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {

        //========Oracle,Amazon,Google,Bloomberg,Meta============//
        List<List<Integer>> l=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        if(root==null){//ye condition agar nahi lagai then null pointer exception
            return l;
        }
        q.add(root);
        while(!q.isEmpty()){//ye execuate hote hi size change hoga like first me 1
        // then after that two
            ArrayList<Integer> list=new ArrayList<>();
            int size=q.size();//ye size change hoga depends on the number of children
            for(int i=0;i<size;i++){
                TreeNode curr=q.remove();
                list.add(curr.val);

                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            l.add(list);

        }
        Collections.reverse(l);//Nested ArrayList ko reverse karne ka tarika
        return l;


        
    }
}