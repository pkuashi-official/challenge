package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class LongestSubstringTest {
    LongestSubstring longestSubstring = new LongestSubstring();

    @Test
    void duplicatedString() {
        assertEquals(1, longestSubstring.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    void lengthOfLongestSubstring() {
        assertEquals(5, longestSubstring.lengthOfLongestSubstring("tmmzuxt"));
    }
}