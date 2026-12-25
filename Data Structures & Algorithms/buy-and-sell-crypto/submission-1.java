class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int left=0, right=1;

        while(left < right && right < prices.length){
            if(prices[left] < prices[right]){
                maxProfit = Math.max(maxProfit, prices[right] - prices[left]);
                 right++;
            } else {
                left = right;
                right++;
            }
        }

        return maxProfit;
    }
}
