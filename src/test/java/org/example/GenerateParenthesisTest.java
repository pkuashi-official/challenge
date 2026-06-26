package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class GenerateParenthesisTest {
    GenerateParenthesis solution = new GenerateParenthesis();

    @Test
    @DisplayName("TC1 - n=1: 只有一种组合 \"()\"")
    void testN1() {
        List<String> result = solution.generateParenthesis(1);

        assertEquals(1, result.size(), "n=1 时结果数量应为 1");
        assertTrue(result.contains("()"), "n=1 时结果必须包含 \"()\"");
    }


    // ----------------------------------------------------------------
    // Test Case 2: n = 2（4 种结果，验证精确内容）
    // ----------------------------------------------------------------
    @Test
    @DisplayName("TC2 - n=2: 精确匹配 2 种合法组合")
    void testN2ExactCombinations() {
        List<String> result = solution.generateParenthesis(2);

        Set<String> expected = new HashSet<>(Arrays.asList("(())", "()()"));
        Set<String> actual   = new HashSet<>(result);

        assertEquals(2, result.size(), "n=2 时结果数量应为 2");
        assertEquals(expected, actual, "n=2 时结果内容不匹配");
    }

    // ----------------------------------------------------------------
    // Test Case 3: n = 3（LeetCode 样例，验证数量与内容）
    // ----------------------------------------------------------------
    @Test
    @DisplayName("TC3 - n=3: 精确匹配 5 种合法组合（LeetCode 样例）")
    void testN3ExactCombinations() {
        List<String> result = solution.generateParenthesis(3);

        Set<String> expected = new HashSet<>(Arrays.asList(
                "((()))", "(()())", "(())()", "()(())", "()()()"
        ));
        Set<String> actual = new HashSet<>(result);

        assertEquals(5, result.size(), "n=3 时结果数量应为 5（第 3 个 Catalan 数）");
        assertEquals(expected, actual, "n=3 时结果内容不匹配");
    }

    // ----------------------------------------------------------------
    // Test Case 4: n = 4（验证数量 + 每个字符串的合法性）
    // 第 4 个 Catalan 数 C4 = 14
    // ----------------------------------------------------------------
    @Test
    @DisplayName("TC4 - n=4: 结果数量为 14，且每个字符串均合法")
    void testN4CountAndValidity() {
        int n = 4;
        List<String> result = solution.generateParenthesis(n);

        // 验证数量（Catalan 数 C4 = 14）
        assertEquals(14, result.size(), "n=4 时结果数量应为 14");

        // 验证每个字符串的合法性
        for (String s : result) {
            assertEquals(n * 2, s.length(),
                    "每个字符串长度应为 " + (n * 2) + "，实际: " + s);
            assertTrue(isValid(s),
                    "字符串 \"" + s + "\" 不是合法的括号组合");
        }

        // 验证无重复
        Set<String> unique = new HashSet<>(result);
        assertEquals(result.size(), unique.size(), "结果中不应包含重复项");
    }

    // ----------------------------------------------------------------
    // Test Case 5: n = 8（约束上限，验证数量 = Catalan 数 C8 = 1430）
    // ----------------------------------------------------------------
    @Test
    @DisplayName("TC5 - n=8: 约束边界，结果数量应为 1430（Catalan 数 C8）")
    void testN8BoundaryCount() {
        List<String> result = solution.generateParenthesis(8);

        // 第 8 个 Catalan 数 C8 = 1430
        assertEquals(1430, result.size(), "n=8 时结果数量应为 1430");

        // 抽样验证：所有字符串长度正确
        for (String s : result) {
            assertEquals(16, s.length(),
                    "n=8 时每个字符串长度应为 16，实际: " + s);
        }

        // 验证无重复
        Set<String> unique = new HashSet<>(result);
        assertEquals(1430, unique.size(), "n=8 结果中不应含重复项");
    }

    // ----------------------------------------------------------------
    // 辅助方法：校验括号字符串是否合法（栈计数法）
    // ----------------------------------------------------------------
    private boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                balance++;
            } else if (c == ')') {
                balance--;
                if (balance < 0) return false;
            }
        }
        return balance == 0;
    }
}