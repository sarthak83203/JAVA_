import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {



     //============ JUSPAY OA QUESTION============//


        // //Simple Approach he like agar vo element vapis aya to uss element 
        // //ko nikal do vo element kabhi exist nahi karna chahiye
        // //ye approach he ki odd number of perfect square hamesha ON rahege
        // ArrayList<Integer> list=new ArrayList<>();
        // for(int i:bulbs){
        //     if(list.contains(i)){
        //         //list.remove(1) this removes element at index 1
        //         //and Integer.valueOf(1) removes the value itself only
        //         list.remove(Integer.valueOf(i));
        //         continue;//because hame vo ongoing value bhi add nahi karni 
        //     }
        //     list.add(i);
        // }
        // Collections.sort(list);
        // return list;
        
        //Trying Frequency Approach
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            max=Math.max(max,bulbs.get(i));

        }
        int freq[]=new int[max+1];
        for(int i=0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]%2==1){//odd number of freq he to add karo
            //ye nahi socha tha 
            // kyuki is example ke liye [1,1,1] agar freq check karoge to list empty rahegi
            //odd number of times if the nmber is repeated then add it 
                list.add(i);

            }
        }
        return list;

    }
}