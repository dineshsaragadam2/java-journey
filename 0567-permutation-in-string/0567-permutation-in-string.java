class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] freq = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < k; i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        for (int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;
            if (right >= k) {
                window[s2.charAt(right - k) - 'a']--;
            }
            if (right >= k - 1) {
                if (Arrays.equals(freq, window)) {
                    return true;
                }
            }
        }
        return false;
    }
}