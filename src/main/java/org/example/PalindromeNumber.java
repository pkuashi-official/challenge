package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        if (x == 0) return true;

        List<String> s = new ArrayList<>();
        while (x > 0) {
            int d = x % 10;
            x = x / 10;
            s.add(Integer.toString(d));
        }

        for (int i = 0; i < s.size() / 2; i++) {
            if (!Objects.equals(s.get(i), s.get(s.size() - i - 1)))
                return false;
        }

        return true;
    }
}
