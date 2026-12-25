import java.util.*;
class Solution {
    public String removeStars(String s) {
        //This can be done using StringBuilder itself using deleteCharAt() func
        // StringBuilder sb=new StringBuilder();
        // char c[]=s.toCharArray();
        // for(char i:c){
        //     if(c!='*'){
        //         sb.append();
        //     }

        // }
        //Stack Approach

        //========= IBM,Google,Amazon OA Questions============//
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='*'){
                st.push(s.charAt(i));
            }else{//if it is star then remove that numbers of character from the stack using pop()
                st.pop();
            }
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
        
    }
}