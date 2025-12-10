package Strings;

import java.util.Arrays;

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        return Arrays.equals(sArr, tArr);
    }

    public static void main(String[] args) {
        String s1 = "anagram";
        String t1 = "nagaram";
        String s2 = "rat";
        String t2 = "car";

        System.out.println("'" + s1 + "' and '" + t1 + "' are anagrams? " + isAnagram(s1, t1)); // true
        System.out.println("'" + s2 + "' and '" + t2 + "' are anagrams? " + isAnagram(s2, t2)); // false
    }
}
