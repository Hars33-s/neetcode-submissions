class Solution {
    public int maxProfit(int[] prices) {
     int maxP=0;
     int buy=prices[0];
     int sell=prices[0];
     for(int i=1;i<prices.length;i++){
        buy=Math.min(prices[i],buy);
        maxP=Math.max(maxP,prices[i]-buy);
     }  
     return maxP;
    }
}
