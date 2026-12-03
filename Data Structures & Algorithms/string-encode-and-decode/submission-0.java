class Solution {

    public String encode(java.util.List<String> strs) {
        StringBuilder s = new StringBuilder();

        for (int i = 0; i < strs.size(); i++) {
            String temp = strs.get(i);

            s.append(temp.length());
            s.append("#");
            s.append(temp);
        }

        return s.toString();
    }

    public java.util.List<String> decode(String str) {
        java.util.List<String> result = new java.util.ArrayList<>();

        int i = 0;

        while (i < str.length()) {

            int j = i;

            while (str.charAt(j) != '#') {
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));

            String temp = str.substring(j + 1, j + 1 + len);

            result.add(temp);

            i = j + 1 + len;
        }

        return result;
    }
}