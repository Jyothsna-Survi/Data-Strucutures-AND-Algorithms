package RecursionAndBacktracking;

import java.util.*;

public class GenerateParentheses {

    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack("", 0, 0, n, res);
        return res;
    }

    private static void backtrack(String s, int open, int close, int max, List<String> res) {
        if (s.length() == max * 2) {
            res.add(s);
            return;
        }

        if (open < max) backtrack(s + "(", open + 1, close, max, res);
        if (close < open) backtrack(s + ")", open, close + 1, max, res);
    }

    public static void main(String[] args) {
        int n = 3;
        List<String> result = generateParenthesis(n);

        System.out.println("All valid parentheses combinations:");
        for (String str : result) {
            System.out.println(str);
        }
    }
}

