class Solution {

      //============ Amazon OA Question============//

    public int minimumAverageDifference(int[] nums) {
        long total=0;
        Long min=Long.MAX_VALUE;
        //jab left and right ki baad kare to sum leker socho
        //total calculate karo
        //left ko loop ki help se aage badhao
        //and total mese left ko substract karo phir remaining part ayega
        for(int i:nums){
            total+=i;
        }
        int n=nums.length;
        long left=0;
        int index=-1;
        for(int i=0;i<nums.length;i++){
            left+=nums[i];
            long diff=Math.abs(left/(i+1)-(total-left)/Math.max(n-i-1,1));
            if(diff<min){
                min=diff;
                index=i;



            }
        }
        return index;



        
    }
}