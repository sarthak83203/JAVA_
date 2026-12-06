import java.util.*;
class Solution {

      //=========== Weekly Contest Problem=======//

    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        while(k>0){
            ArrayList<Integer> list=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                int val=nums[i];
                if(i>0 && (nums[i]>nums[i-1])){
                    val++;
                }
                if(i<n-1 && (nums[i]<=nums[i+1])){
                   val--;
                }
                list.add(val);
                //first for loops runs
            }

            for(int i=0;i<n;i++){
                nums[i]=list.get(i);
            }
            k--;
           
          }
            
        
        return nums;    
    }
}