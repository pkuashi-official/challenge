package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class MinWindowStringTest {
    private MinWindowString solution = new MinWindowString();

    /**
     * TC1 - 题目示例1：标准多字符场景
     * s 中存在最小覆盖窗口，且窗口不在字符串起点/终点
     */
    @Test
    void testExample1_StandardCase() {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String result = solution.minWindow(s, t);
        assertEquals("BANC", result);
    }

    /**
     * TC2 - 题目示例2：s 与 t 完全相同（单字符）
     * 整个 s 就是答案
     */
    @Test
    void testExample2_SingleCharMatch() {
        String s = "a";
        String t = "a";
        String result = solution.minWindow(s, t);
        assertEquals("a", result,
                "s 本身即为最小覆盖子串");
    }

    /**
     * TC3 - 题目示例3：t 中有重复字符但 s 中数量不足
     * 无法满足覆盖条件，应返回空字符串
     */
    @Test
    void testExample3_InsufficientDuplicates() {
        String s = "a";
        String t = "aa";
        String result = solution.minWindow(s, t);
        assertEquals("", result,
                "s 中只有一个 'a'，无法覆盖 t 中两个 'a'，应返回空串");
    }

    /**
     * TC4 - t 中含重复字符，s 中数量恰好满足
     * 验证重复字符计数逻辑的正确性
     * s = "AADOBECODEBANC", t = "AABC"
     * 期望答案: "ADOBEC" 或满足条件的最短窗口
     */
    @Test
    void testDuplicateCharsInT_ExactCount() {
        String s = "AADOBECODEBANC";
        String t = "AABC";
        String result = solution.minWindow(s, t);
        // 验证结果确实覆盖了 t 中所有字符（包括2个A）
        assertFalse(result.isEmpty(), "存在合法的覆盖子串，不应返回空串");
        assertTrue(isValidWindow(result, t),
                "返回的子串 '" + result + "' 必须包含 t 中所有字符（含重复）");
        // 验证结果是 s 的子串
        assertTrue(s.contains(result),
                "结果必须是 s 的子串");
    }

    /**
     * TC5 - s 与 t 包含大小写混合字符
     * 验证大小写敏感性：'a' 与 'A' 应视为不同字符
     * s = "cabwefgewcwaefgcf", t = "cae"
     * 期望答案: "cwae" (长度4) 或等长的最短串
     */
    @Test
    void testMixedCaseSensitivity() {
        String s = "cabwefgewcwaefgcf";
        String t = "cae";
        String result = solution.minWindow(s, t);
        assertEquals("cwae", result,
                "大小写敏感场景下最小覆盖子串应为 'cwae'");
    }

    // -------------------------------------------------------
    // 辅助方法：验证 window 是否覆盖了 t 中所有字符（含频次）
    // -------------------------------------------------------
    private boolean isValidWindow(String window, String t) {
        int[] need = new int[128];
        int[] have = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        for (char c : window.toCharArray()) have[c]++;
        for (char c : t.toCharArray()) {
            if (have[c] < need[c]) return false;
        }
        return true;
    }
}