class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;  // Pointer 1: Buy day
        int right = 1; // Pointer 2: Sell day
        int maxdif = 0;

        while (right < prices.length) {
            if (prices[left] < prices[right]) {
                int diff = prices[right] - prices[left];
                if (diff > maxdif) {
                    maxdif = diff;
                }
            } else {
                // Found a lower price, move the buy pointer here
                left = right;
            }
            right++; // Always move the sell pointer forward
        }

        return maxdif;
    }
}
