class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq = new int[26];
        int[] window = new int[26];
        List<Integer> result = new ArrayList<>();
        int k = p.length();
        if (s.length() < k) {
            return result;
        }
        for (int i = 0; i < k; i++) {
            freq[p.charAt(i) - 'a']++;
        }
        for (int right = 0; right < s.length(); right++) {
            window[s.charAt(right) - 'a']++;
            if (right >= k) {
                window[s.charAt(right - k) - 'a']--;
            }
            if (right >= k - 1) {
                if (Arrays.equals(freq, window)) {
                    result.add(right - k + 1);
                }
            }
        }
        return result;
    }
}