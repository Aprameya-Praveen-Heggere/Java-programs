class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Count frequencies for s1 and the first window in s2
        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        // Slide the window across the rest of s2
        for (int i = s1.length(); i < s2.length(); i++) {
            if (matches(s1Count, windowCount)) {
                return true;
            }
            // Add the new character on the right
            windowCount[s2.charAt(i) - 'a']++;
            // Remove the old character on the left
            windowCount[s2.charAt(i - s1.length()) - 'a']--;
        }

        return matches(s1Count, windowCount);
    }

    private boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
