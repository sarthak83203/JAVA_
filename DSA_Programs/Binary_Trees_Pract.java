import java.util.*;
public class Binary_Trees_Pract {
    static class Node{//ye basic he Node wala
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class Binary_Tree{
        static int idx=-1;//static isliye kyuki hum chahate he ki har recursion me hamara index update ho
        public static Node BuildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode=new Node(nodes[idx]);//first make the node then add their Children
            newNode.left=BuildTree(nodes);
            newNode.right=BuildTree(nodes);

            return newNode;

        }
    }


    public static void main(String args[]){
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        //pre-order means parent node then left child and then right child
    //       1
    //      / \
    //     2    3          N=NULL
    //    / \    \
    //   4   5    6
    //  / \  / \  / \
    // N   N N  N  N   N
    //    
    //    
        Binary_Tree tree=new Binary_Tree();
        Node root=tree.BuildTree(nodes);
        System.out.println(root.data);

    }
    
}
