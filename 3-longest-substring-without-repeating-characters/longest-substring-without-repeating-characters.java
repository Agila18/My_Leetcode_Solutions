class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int len=0;
        int maxLen=0;
        for(int i=0;i<n;i++){
            int[] hash=new int[256];
            Arrays.fill(hash,-1);
           for(int j=i;j<n;j++){
            if(hash[s.charAt(j)]==1){
                 break;
            }
            len=j-i+1;
            hash[s.charAt(j)]=1;
            maxLen=Math.max(len,maxLen);
            }
        }
    
    return maxLen;
    }

}