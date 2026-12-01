class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        java.util.Arrays.sort(nums);

        int count = 1;
        int maxcount = count;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                continue;
            }
            else if (nums[i] + 1 == nums[i + 1]) {
                count++;

                if (count > maxcount) {
                    maxcount = count;
                }
            }
            else {
                count = 1;
            }
        }

        return maxcount;
    }
}