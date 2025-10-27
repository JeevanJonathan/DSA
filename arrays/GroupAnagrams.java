package arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] str = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> result =  groupAnagrams(str);
        System.out.println(result);
    }

    private static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String key = getHash(strs[i]);

            if (!map.containsKey(key)) {
                map.put(key, result.size());
                result.add(new ArrayList<>());
            }

            result.get(map.get(key)).add(strs[i]);
        }

        return result;
    }

    static String getHash(String str) {
        StringBuilder sb = new StringBuilder();
        int[] freq = new int[26];

        for (char ch : str.toCharArray())
            freq[ch - 'a']++;

        for (int i = 0; i < 26; i++) {
            sb.append("#");
            sb.append(freq[i]);
        }

        return sb.toString();
    }
}
