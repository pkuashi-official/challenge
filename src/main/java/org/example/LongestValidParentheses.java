package org.example;

public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        if (null == s || s.length() <= 1) return 0;

        boolean[][] dp = new boolean[s.length()][s.length()];
        short[] pairedIndex = new short[s.length()];
        for (int i = 0; i < s.length(); i++) pairedIndex[i] = -1;

        for (int i = 1; i < s.length(); i = i + 2) {
            for (int j = 0; j + i < s.length(); j++) {
                if (i == 1) {
                    dp[j][j+i] = (s.charAt(j) == '(' && s.charAt(j+i) == ')');
                    if (dp[j][j+i]) pairedIndex[j] = (short) (j+i);
                    continue;
                }

                if (!(s.charAt(j) == '(') || !(s.charAt(j+i) == ')')) {
                    dp[j][j+i] = false;
                    continue;
                }

                if (s.charAt(j) == '(' && s.charAt(j+i) == ')' && dp[j + 1][j + i - 1]) {
                    dp[j][j + i] = true;
                    pairedIndex[j] = (short)(j+i);
                    continue;
                }

                int k = pairedIndex[j];
                if (k == -1) continue;

                if (dp[k+1][j+i]) {
                    dp[j][j + i] = true;
                    pairedIndex[j] = (short)(j+i);
                }
            }
        }

        int max = 0;
        for (int i = 1; i < s.length(); i = i + 2) {
            for (int j = 0; j + i < s.length(); j++) {
                if (dp[j][j+i]) {
                    int length = i + 1;
                    if (length > max) max = length;
                }
            }
        }

        return max;
    }
}
