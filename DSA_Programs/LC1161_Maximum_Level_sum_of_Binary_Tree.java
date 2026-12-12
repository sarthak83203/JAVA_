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
    //YE SAME HE LEVEL ORDER TRAVERSAL KA APPROACH//
    //Like first add root in the queue
    //then inside while loop initialize the size 
    //now abhi jaise jaise left and right add hoge queue me 
    //uss hisab se size depend karega
    //like for example 
    //root ke child 3 and 4 he then 
    //usse list me dalo and ussike children ko queue me dalo aab loop two times run hoga
    //and uske children add hote jayege
    //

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