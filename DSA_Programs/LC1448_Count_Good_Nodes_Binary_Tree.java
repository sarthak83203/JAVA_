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
    public int goodNodes(TreeNode root) {

  //========== READ QUESTION PROPERLY LITTLE BIT TWISTED WHILE THINKING=============//
    //==============DocuSign,Goldman Sachs,Amazon,Google OA Questions==========//

        ArrayList<Integer> list=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        Queue<Integer> maxQ=new LinkedList<>();//isme hum max values store karege uske children unke children keliye
        q.add(root);
        maxQ.add(root.val);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode curr=q.remove();
                int value=maxQ.remove();//previous max nikala 
                //Inshot Left apna part and right apna part sambhalega
                //left side apna maximum prev max se compare karega
                //same for right Side
                
                if(curr.val>=value){
                    list.add(curr.val);
                }
                value=Math.max(value,curr.val);//now abhi curr maximum bana he 
                //jo ki unke children ke liye help hoga compare karne me
                if(curr.left!=null){
                    q.add(curr.left);
                    maxQ.add(value);//ye left ke liye
                    //like 4 max he to 5 ke liye help hoga compare karne me ab tak 3 tha
                    //now abhi 4 hoga max and vo aage compare hoga


                }
                //in shot jo maximum hoga usse Maxq me store karege and vo aage check hoga
                //uske chidren ke liye

                //MINE BIGGER MISTAKE I AM FIXING THE ROOT but maximum har ek point pe chnage hoga
                //and vo hi twice add hoga 
                if(curr.right!=null){
                    q.add(curr.right);
                    maxQ.add(value);
                }
            }
        }
        return list.size();

        
    }
}