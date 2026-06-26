package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PalindromeNumberTest {

    private final PalindromeNumber solution = new PalindromeNumber();

    @Test
    void testPositivePalindrome() {
        // 121 正向和反向读取相同，是回文数
        assertTrue(solution.isPalindrome(121));
    }

    @Test
    void testNegativeNumber() {
        // 负数不可能是回文数（负号导致正反读取不一致）
        assertFalse(solution.isPalindrome(-121));
    }

    @Test
    void testTrailingZero() {
        // 末尾为0的正数（除0本身外）不是回文数
        assertFalse(solution.isPalindrome(10));
    }

    @Test
    void testZero() {
        // 0 是回文数
        assertTrue(solution.isPalindrome(0));
    }

    @Test
    void testMaxBoundary() {
        // 接近 Integer.MAX_VALUE（2^31 - 1 = 2147483647），非回文数
        assertFalse(solution.isPalindrome(Integer.MAX_VALUE));
    }
}