class Solution {

    //===========Cred,Walmart Labs,Capgemini,Amazon,Bloomberg OA Questions========//
    public int maxFrequencyElements(int[] nums) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int freq[]=new int[max+1];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }
        int max1=Integer.MIN_VALUE;
       
        for(int i=0;i<freq.length;i++){
           max1=Math.max(max1,freq[i]);
        }
        int sum=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]==max1){
                sum+=freq[i];
            }
        }
        return sum;
        
        
    }
}