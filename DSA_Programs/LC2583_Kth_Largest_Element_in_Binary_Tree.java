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
    //for this  i was thinking of sorting but we can make it optimal by PriorityQueue
    //PriorityQueue me hum sum ko add karege and size uski k se jyada na ho
    //baas itna check karte rahege
    public long kthLargestLevelSum(TreeNode root, int k) {

        //============ Visa,Amazon,Bloomberg,Google OA Questions===========// 
        Queue<TreeNode> q=new LinkedList<>();
        PriorityQueue<Long> pq=new PriorityQueue<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            long sum=0;
            
            for(int i=0;i<size;i++){
                TreeNode curr=q.remove();
                sum=sum+curr.val;
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }

            }
            pq.add(sum);
            
            //bass ye hi se hum k element hi rakhege
            //and vo k element hamesha PriorityQueue ke peek pe hoga
            //isme ye phayda he ki agar k=2 he and to pq me baas 2 hi element rakho 
            //jisse uska peek hamara answer hoga 


            if(pq.size()>k){
                pq.remove();
            } 
    
        }
        if(pq.size()<k){
            return -1;
        }
        return pq.peek();    
    }
    // public static long max(ArrayList<Long> l){
    //     long first=Long.MIN_VALUE;
    //     long second=Long.MIN_VALUE;
    //     for(long i:l){
    //         if(i>first){
    //             second=first;
    //             first=i;
    //         }else if(i>second){
    //             second=i;
    //         }
    //     }
    //     return second;
    // }
}