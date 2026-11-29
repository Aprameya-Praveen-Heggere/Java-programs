class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        java.util.Arrays.sort(nums);

        int n = nums.length;
        int[][] arr = new int[n][2];

        int count = 0;
        int index = 0;

        for (int i = 0; i < n; i++) {

            count++;

            if (i == n - 1 || nums[i] != nums[i + 1]) {

                arr[index][0] = nums[i];
                arr[index][1] = count;

                index++;
                count = 0;
            }
        }

        // Sort according to frequency (descending)
        for (int i = 0; i < index; i++) {
            for (int j = 0; j < index - i - 1; j++) {

                if (arr[j][1] < arr[j + 1][1]) {

                    int temp1 = arr[j][0];
                    int temp2 = arr[j][1];

                    arr[j][0] = arr[j + 1][0];
                    arr[j][1] = arr[j + 1][1];

                    arr[j + 1][0] = temp1;
                    arr[j + 1][1] = temp2;
                }
            }
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = arr[i][0];
        }

        return result;
    }
}