class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return ans;
        }
        String[] keypad = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };
        ans.add("");
        for (int i = 0; i < digits.length(); i++) {
            String letters = keypad[digits.charAt(i) - '0'];
            List<String> temp = new ArrayList<>();
            for (String prefix : ans) {
                for (int j = 0; j < letters.length(); j++) {
                    temp.add(prefix + letters.charAt(j));
                }
            }
            ans = temp;
        }
        return ans;
    }
}