class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];

        int prod = 1;
        int zero = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                zero++;
            } else {
                prod *= nums[i];
            }
        }

        if (zero > 1) {
            return output;
        }

        if (zero == 1) {
            for (int i = 0; i < n; i++) {
                if (nums[i] == 0) {
                    output[i] = prod;
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                output[i] = prod / nums[i];
            }
        }

        return output;
    }
}