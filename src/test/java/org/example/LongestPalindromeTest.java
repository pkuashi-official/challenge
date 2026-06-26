package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


class LongestPalindromeTest {

    // TC-1: 题目示例 — 奇数长度回文
    @Test
    void testOddLengthPalindrome() {
        LongestPalindrome sol = new LongestPalindrome();
        String result = sol.longestPalindrome("babad");
        assertTrue(result.equals("bab") || result.equals("aba"),
                "Expected 'bab' or 'aba' but got: " + result);
    }

    // TC-2: 题目示例 — 偶数长度回文
    @Test
    void testEvenLengthPalindrome() {
        LongestPalindrome sol = new LongestPalindrome();
        assertEquals("bb", sol.longestPalindrome("cbbd"));
    }

    // TC-3: 边界 — 单字符字符串
    @Test
    void testSingleCharacter() {
        LongestPalindrome sol = new LongestPalindrome();
        assertEquals("a", sol.longestPalindrome("a"));
    }

    // TC-4: 极端 — 全字符相同
    @Test
    void testAllSameCharacters() {
        LongestPalindrome sol = new LongestPalindrome();
        assertEquals("aaaa", sol.longestPalindrome("aaaa"));
    }

    // TC-5: 典型 — 回文嵌套在中间
    @Test
    void testPalindromeInMiddle() {
        LongestPalindrome sol = new LongestPalindrome();
        assertEquals("racecar", sol.longestPalindrome("abcracecarxyz"));
    }
}