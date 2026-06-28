package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MinWindowString {
    public String minWindow(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        for (int i = 0; i < t.length(); i++)
            tMap.merge(t.charAt(i), 1, Integer::sum);

        int l = 0, r = 0, start = 0;
        int minLength = Integer.MAX_VALUE;
        int formed = 0;

        for (;r < s.length(); r++) {
            char c = s.charAt(r);
            sMap.merge(c, 1, Integer::sum);
            if (tMap.containsKey(c) && Objects.equals(sMap.get(c), tMap.get(c)))
                formed++;

            if (formed == tMap.size() && r - l + 1 < minLength) {
                minLength = r - l + 1;
                start = l;
            }

            while (formed == tMap.size()) {
                if (r - l + 1 < minLength) {
                    minLength = r - l + 1;
                    start = l;
                }

                char lc = s.charAt(l++);
                sMap.merge(lc, -1, Integer::sum);
                if (tMap.containsKey(lc) && sMap.get(lc) < tMap.get(lc))
                    formed--;
            }
        }

        if (minLength == Integer.MAX_VALUE) return "";
        return s.substring(start, start+minLength);
    }
}
