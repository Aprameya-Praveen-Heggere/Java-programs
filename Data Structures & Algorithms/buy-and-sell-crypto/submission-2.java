class Solution {
    public int maxProfit(int[] prices) {
        int left = 0; // Buy day
        int maxdif = 0;

        // 'right' is the sell day expanding our window
        for (int right = 1; right < prices.length; right++) {
            if (prices[right] > prices[left]) {
                int diff = prices[right] - prices[left];
                if (diff > maxdif) {
                    maxdif = diff;
                }
            } else {
                // Found a cheaper price, slide buy day to 'right'
                left = right;
            }
        }

        return maxdif;
    }
}
