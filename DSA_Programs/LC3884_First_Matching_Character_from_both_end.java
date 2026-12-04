class Solution {
    public int firstMatchingIndex(String s) {
        StringBuilder sb=new StringBuilder();
        char st[]=s.toCharArray();
        int start=0;
        int end=st.length-1;
        while(start<=end){
            if(st[start]==st[end]){
                return start;
            }
            start++;
            end--;
        }
        return -1;

        
    }
}