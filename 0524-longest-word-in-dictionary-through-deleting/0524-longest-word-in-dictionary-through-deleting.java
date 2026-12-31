class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String best = "";

        for (String word : dictionary) {
            if (!isSubsequence(s, word)) {
                continue;
            }
            if (word.length() > best.length() ||
                (word.length() == best.length() && word.compareTo(best) < 0)) {
                best = word;
            }
        }

        return best;
    }

    private boolean isSubsequence(String s, String word) {
        int i = 0;
        int j = 0;

        while (i < s.length() && j < word.length()) {
            if (s.charAt(i) == word.charAt(j)) {
                j++;
            }
            i++;
        }

        return j == word.length();
    }
}