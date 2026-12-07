class Solution {
    public int minimumBuckets(String hamsters) {

        //========== Grab,Geico,Palo Alto Networks OA Questions=============//
        char s[]=hamsters.toCharArray();
        int ans=0;
        int n=s.length;
        for(int i=0;i<s.length;i++){
            if(s[i]=='H'){
              //basically minimum number of bucket placed karne he jisse ki 
              //two hamsters can  get feed and and also can share bucket
                if((i+1<n && s[i+1]=='B') || (i>0 && s[i-1]=='B')){
                    //iska matlab two hamsters can share buckets
                    continue;
                }
                if(i+1<n && s[i+1]=='.'){
                    //hum condion ko ulyta nahi kar sakte that will  give maximum
                    s[i+1]='B';
                    ans++;//it means bucket place kar diya
                }else if(i>0 && s[i-1]=='.'){
                    s[i-1]='B';
                    ans++;//it means bucket place kar diya he
                }else{
                    return -1;
                }
            }
        }
         return ans;
        
    }
}