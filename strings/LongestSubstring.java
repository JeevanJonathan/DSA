package strings;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {

    static int findSolution(String str) {
        int n = str.length();
        int left = 0, right = 0;
        int result = 0;

        Set<Character> characterSet = new HashSet<>();

        while (right < n) {
            char ch = str.charAt(right);

            while (characterSet.contains(ch)) {
                characterSet.remove(ch);
                left++;
            }

            characterSet.add(ch);
            result = Math.max(result, right - left + 1);
            right++;
        }
        return result;
    }

    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println(findSolution(str));
    }
}
