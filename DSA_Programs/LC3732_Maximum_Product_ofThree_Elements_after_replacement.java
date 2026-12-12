class Solution {
    public long maxProduct(int[] nums) {
    
    //========== Google OA Question============//

        long first=0;
        long second=0;
        //isme 1st largest and second largests ko multiply karna he 
        //bas ye logic test case se pata chala
        //This is Greedy Approach
        for(int num:nums){
            long value=Math.abs(num);
            if(value>first){//if is true then don't look for else if no need
                second=first;
                first=value;
            }else if(value>second){
                second=value;

            }
        }
        return first*second*100000;
    }
}