class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        if(nums.length==1) return nums[0];
        Arrays.fill(dp,-1);
        int prev2=nums[0];
        int prev1=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            int take=nums[i]+prev2;
            int not_take=prev1;
            int curr=Math.max(take,not_take);
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
}