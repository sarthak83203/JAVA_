import java.util.*;
class Solution {
    public String resultingString(String s) {

        //========= Meta OA Question ==========//

        Stack<Integer> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            //isme ASCII value +1 -1 se differ dekha 
            //baad me question me bola tha ki a and z adjacent hona chahiye
            //so added one condition ki peek agar a hoga to string me traverse karne wala 
            //z hona chahiye
            int h=(int)s.charAt(i);
            if(!st.isEmpty() && ((st.peek()==h+1) || (st.peek()==h-1) || (st.peek()=='a' && h=='z') || (st.peek()=='z' && h=='a'))){
                st.pop();

            }else{
                st.push(h);
            }

        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append((char)(int)st.pop());
        }
        return sb.reverse().toString();
       
    }
}