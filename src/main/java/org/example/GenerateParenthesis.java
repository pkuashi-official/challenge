package org.example;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        String s = "(";
        generate(s, n-1, 1, n, result);

        return result;
    }

    private void generate(String s, int remainingLeft, int unpairedLeft, int n, List<String> r) {
        if (s.length() == 2*n) r.add(s);

        if (remainingLeft > 0)
            generate(s + "(", remainingLeft - 1, unpairedLeft + 1, n, r);

        if (unpairedLeft > 0)
            generate(s + ")", remainingLeft, unpairedLeft - 1, n, r);
    }
}
