package Tries;

import java.util.*;

class TrieNode {
    TrieNode[] children;
    boolean isWord;

    public TrieNode() {
        children = new TrieNode[26]; // lowercase a-z
        isWord = false;
    }
}

class Trie {
    TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // Insert a word into Trie
    public void insert(String word) {
        TrieNode cur = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (cur.children[idx] == null) {
                cur.children[idx] = new TrieNode();
            }
            cur = cur.children[idx];
        }
        cur.isWord = true;
    }
}

public class WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        Trie trie = new Trie();
        for (String word : wordDict) trie.insert(word);

        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // empty string can always be segmented

        for (int i = 0; i < n; i++) {
            if (!dp[i]) continue;
            TrieNode cur = trie.root;

            for (int j = i; j < n; j++) {
                char c = s.charAt(j);
                if (cur.children[c - 'a'] == null) break;
                cur = cur.children[c - 'a'];
                if (cur.isWord) dp[j + 1] = true;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        String s1 = "leetcode";
        List<String> dict1 = Arrays.asList("leet", "code");
        System.out.println("Can '" + s1 + "' be segmented? " + wordBreak(s1, dict1)); // true

        String s2 = "applepenapple";
        List<String> dict2 = Arrays.asList("apple", "pen");
        System.out.println("Can '" + s2 + "' be segmented? " + wordBreak(s2, dict2)); // true

        String s3 = "catsandog";
        List<String> dict3 = Arrays.asList("cats", "dog", "sand", "and", "cat");
        System.out.println("Can '" + s3 + "' be segmented? " + wordBreak(s3, dict3)); // false
    }
}

