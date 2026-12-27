import java.util.*;
class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        boolean[] remove = new boolean[n];
        Deque<Integer> openIndices = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openIndices.push(i);
            } else if (c == ')') {
                if (openIndices.isEmpty()) {
                    remove[i] = true; 
                } else {
                    openIndices.pop(); 
                }
            }
        }
        while (!openIndices.isEmpty()) {
            remove[openIndices.pop()] = true;
        }
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            if (!remove[i]) {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}