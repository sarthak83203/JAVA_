class Solution {
    public int smallestRepunitDivByK(int k) {

      //========== LOgical Question he sochana padega thoda==========//
      //==========Google,TCS,Bloomberg,Amazon OA Questions===========//

        if(k==1){
            return 1;
        }
        if(k%2==0|| k%5==0){
            return -1;//agar 2 and 5 se hoga matlab sab 1 nahi hoga
        }
        int rem=0;
        for(int i=1;i<=k;i++){
            //ek trick agar maan le ki continous 1 chahiye to rem=0 se (rem*10+1)%k karke answer aa sakta he
            rem=(rem*10+1)%k;//ye formula banana padega just dry run the test case
            if(rem==0){//iska matlab hum last tak pahuch gaye he
                return i;
            }

        }
        return -1;
        
    }
}