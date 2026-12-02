class Solution {
    public int maxProfit(int[] prices) {
        int maxp=0;
        int cpmin=prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i]<cpmin){
                cpmin=prices[i];
            }
            else{
                int profit=prices[i]-cpmin;
                maxp=Math.max(maxp,profit);
            }
        }
        return maxp;
    }
}