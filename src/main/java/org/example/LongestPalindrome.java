package org.example;

public class LongestPalindrome {
    public String longestPalindrome(String s) {
        if (s == null) return null;
        if (s.isEmpty()) return null;

        int max = 0;
        String maxString = null;
        for (int i = 0; i < s.length(); i++) {
            String r = getLongestPalindromeStringCenterAt(i, s);
            if (r != null && r.length() > max) {
                max = r.length();
                maxString = r;
            }

            String r2 = getDoubleLongestPalindromeStringCenterAt(i, s);
            if (r2 != null && r2.length() > max) {
                max = r2.length();
                maxString = r2;
            }
        }

        return maxString;
    }

    private String getLongestPalindromeStringCenterAt(int i, String s) {
        int maxLength = Math.min(i + 1, s.length() - i);

        int m = 0;
        for (; m < maxLength; m++) {
            if (s.charAt(i-m) != s.charAt(i+m)) break;
        }

        return s.substring(i - m + 1, i + m);
    }

    private String getDoubleLongestPalindromeStringCenterAt(int i, String s) {
        if (i + 1 >= s.length()) return null;
        if (s.charAt(i) != s.charAt(i+1)) return null;
        int maxLength = Math.min(i + 1, s.length() - i - 1);
        int m = 0;
        for (; m < maxLength; m++) {
            if (s.charAt(i - m) != s.charAt(i + m + 1)) break;
        }

        var r = s.substring(i - m + 1, i + m + 1);
        return r;
    }
}
