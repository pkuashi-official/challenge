package org.example;

import java.util.*;

public class LongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        int r = 0, max = 0, start = 0;
        HashMap<Character, Integer> existingCharMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!existingCharMap.containsKey(c)) {
                existingCharMap.put(c, i);
                r++;
            }
            else {
                if (r > max) max = r;
                var sub = s.substring(start, start + r);
                System.out.printf("substring=%s%n", sub);
                int index = existingCharMap.get(c);

                for (int j = start; j < index; j++)
                    existingCharMap.remove(s.charAt(j));
                existingCharMap.put(c, i);

                r = r - index + start;
                start = index + 1;
                System.out.printf("newStart=%d, max=%d, newR=%d%n", start, max, r);
            }
        }

        if (r > max) max = r;

        return max;
    }
}