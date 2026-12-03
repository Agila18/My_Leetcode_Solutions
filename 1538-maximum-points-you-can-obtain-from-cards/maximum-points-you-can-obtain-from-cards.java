class Solution {
    public int maxScore(int[] nums, int k) {
        int lsum=0;
        int rsum=0;
        for(int i=0;i<k;i++){
            lsum+=nums[i];
        }
        int maxSum=lsum;
        int right=nums.length-1;
        for(int i=k-1;i>=0;i--){
            lsum-=nums[i];
            rsum+=nums[right];
            right--;
            maxSum=Math.max(maxSum,lsum+rsum);
        }
        return maxSum;
    }
}