
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            int max = 0;
            int number = 0;

            for (int key : map.keySet()) {
                if (map.get(key) > max) {
                    max = map.get(key);
                    number = key;
                }
            }

            result[i] = number;
            map.remove(number);
        }

        return result;
    }
}
