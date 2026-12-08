class Solution {
    public int longestOnes(int[] nums, int k) {
        //Sliding window approach
        int l=0,r=0,maxLen=0,zeroes=0;
        while(r<nums.length){
            if(nums[r]==0)zeroes++;
            if(zeroes<=k){
                int len=r-l+1;
                maxLen=Math.max(maxLen,len);
            }
            else{
                if(nums[l]==0) zeroes--;
                l++;
            }
            r++;
        }
    return maxLen;       
    }
}