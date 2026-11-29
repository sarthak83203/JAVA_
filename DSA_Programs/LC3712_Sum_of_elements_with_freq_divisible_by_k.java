class Solution {
    public int sumDivisibleByK(int[] nums, int k) {

        //=========== EASY HE==========//
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);

        }
        int freq[]=new int[max+1];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }
        int sum=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]%k==0){
                while(freq[i]>0){
                   sum+=i;
                   freq[i]--;
                }     
            }
        }
        return sum;
        
    }
}