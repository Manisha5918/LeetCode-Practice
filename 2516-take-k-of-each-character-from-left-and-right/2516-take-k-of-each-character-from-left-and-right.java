class Solution {
    public int takeCharacters(String s, int k) {
        int n = s.length();
        int[] total = new int[3];
        for (char c : s.toCharArray()) {
            total[c - 'a']++;
        }
        if (total[0] < k || total[1] < k || total[2] < k) {
            return -1;
        }
        int[] window = new int[3];
        int maxKeep = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            window[s.charAt(right) - 'a']++;
            while (left <= right && (total[0] - window[0] < k ||
                    total[1] - window[1] < k ||
                    total[2] - window[2] < k)) {
                window[s.charAt(left) - 'a']--;
                left++;
            }
            maxKeep = Math.max(maxKeep, right - left + 1);
        }
        return n - maxKeep;
    }
}