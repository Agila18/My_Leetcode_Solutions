class Solution {
    public int characterReplacement(String s, int k) {
        //Sliding window
        int l=0,r=0,maxf=0,maxLen=0,n=s.length();
        int[] hash=new int[26];
        while(r<n){
            hash[s.charAt(r)-'A']++;
            maxf=Math.max(maxf,hash[s.charAt(r)-'A']);
            //Not valid
            while((r-l+1)-maxf>k){
                hash[s.charAt(l)-'A']--;
                maxf=0;
                //Again update maxf
                for(int i=0;i<26;i++){
                    maxf=Math.max(maxf,hash[i]);
                }
                l++;
            }
            //valid
            if((r-l+1)-maxf<=k){
                maxLen=Math.max(maxLen,r-l+1);
            }
            r++;
        }
        return maxLen;
    }
}