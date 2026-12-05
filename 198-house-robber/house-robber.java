class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        if(nums.length==1) return nums[0];
        Arrays.fill(dp,-1);
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            int take=nums[i]+dp[i-2];
            int not_take=dp[i-1];
            dp[i]=Math.max(take,not_take);
        }
        return dp[nums.length-1];
    }
}