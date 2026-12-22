class Solution {
    public int maxProfit(int[] prices) {
        int maxdif = 0;
        int minPrice = prices[0]; // Keep track of the lowest buy price so far
        
        for (int i = 1; i < prices.length; i++) {
            // Calculate profit if we sell today (at index i)
            int diff = prices[i] - minPrice;
            
            if (diff > maxdif) {
                maxdif = diff;
            }
            
            // Update minPrice if today's price is lower
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }
        
        return maxdif;
    }
}
