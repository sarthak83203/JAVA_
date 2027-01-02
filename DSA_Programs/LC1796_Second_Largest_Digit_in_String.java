import java.util.*;
class Solution {
    public int secondHighest(String s) {
        //Using PriorityQueue
        //========= Softwire,Google OA Questions==========//


        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int d=s.charAt(i)-'0';
                if(!pq.contains(d)){//contains work with PriorityQueue
                    pq.add(d);
                    if(pq.size()>2){
                       pq.poll();
                }

                }
               
            }
        }
        if(pq.size()<2){
            return -1;
        }
        
        return pq.peek();

        
    }
}