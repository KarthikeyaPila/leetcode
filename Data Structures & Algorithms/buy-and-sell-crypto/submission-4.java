class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyPrice = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < buyPrice) {
                // single day choose, so that you max it out.
                buyPrice = prices[i];
            } else {
                // sell when the profit is more than the buyprice.
                maxProfit = Math.max(maxProfit, prices[i] - buyPrice);
            }   
        }
        return maxProfit;
    }
}
