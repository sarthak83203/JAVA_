/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    ArrayList<Integer> list=new ArrayList<>();

   //============= Amazon,Google OA Questions==========//

    public List<Integer> preorder(Node root) {
        
        if(root==null){
            return list;
        }
        list.add(root.val);
        for(Node child:root.children){//he har ek children pe jakar 
        //preorder(1) means add hoga list me 1 and children hoge 3 2 4
        //then 3 pe jaker preorder(3) hoga then list me 3 add hoga and then
        // children hoge 5 and 6 then same chiz repeat hogi

        //agar root.val is 1 then root.children [3,2,4]
        //in shot root.chidren is is the array of the children like [3,2,4]
            preorder(child);//har ek recursive call new ArrayList banayega and 
            //vo arraylist ko update karta jayega
            //jisse element add hone ki jagah element ussi jagah update ho jayege
        }
        return list;
        
    }
}