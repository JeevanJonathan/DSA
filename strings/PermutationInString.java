package strings;

import java.util.HashSet;
import java.util.Set;

public class PermutationInString {

    static boolean checkPermutation(int[] map1, int[] map2) {
        for (int i = 0; i < 26; i++) {
            if (map1[i] != map2[i])
                return false;
        }

        return true;
    }

    static boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) return false;

        int[] freqS1 = new int[26];
        int[] freqS2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freqS1[s1.charAt(i) - 'a']++;
            freqS2[s2.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (checkPermutation(freqS1, freqS2)) return true;

            freqS2[s2.charAt(i + s1.length()) - 'a']++;
            freqS2[s2.charAt(i) - 'a']--;
        }

        return checkPermutation(freqS1, freqS2);
    }

    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
        System.out.println(checkInclusion(s1, s2));
    }
}
