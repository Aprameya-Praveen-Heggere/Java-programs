
class Solution {
    public java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {
        java.util.HashMap<String, java.util.List<String>> map = new java.util.HashMap<>();

        for (String s : strs) {
            char[] ch = s.toCharArray();
            java.util.Arrays.sort(ch);

            String key = new String(ch);

            if (!map.containsKey(key)) {
                map.put(key, new java.util.ArrayList<>());
            }

            map.get(key).add(s);
        }

        return new java.util.ArrayList<>(map.values());
    }
}
