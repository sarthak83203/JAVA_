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
    public List<Integer> largestValues(TreeNode root) {
        //LEVEL ORDER TRAVERSAL APPROACH

        //========== LinkedIn,Apple,Bloomberg,Amazon===========//
        ArrayList<Integer> list=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        if(root==null){
            return list;//if root is null then return list always
        }
        
        while(!q.isEmpty()){
            int size=q.size();
            ArrayList<Integer> l=new ArrayList<>();
            int max=Integer.MIN_VALUE;
            
            for(int i=0;i<size;i++){
                TreeNode curr=q.remove();
                l.add(curr.val);
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }

            }
            //This Collections.max help us to get the maximum value from the list
            // int h=Collections.max(l);//ye Collections.max yaad rakhna
            int h=max(l);//it will be l not ArrayList<Integer> l function passes only name of the list
            list.add(h);
        
     
        }
        return list;
        
    }
    public static int max(ArrayList<Integer> l){
         int max=Integer.MIN_VALUE;
         for(int i:l){
            if(i>max){
                max=i;
            }
         }
         return max;
    }
}