package strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FindIntersection {

    static String findIntersection(String[] strArr) {
        String[] first = strArr[0].split(","); // 1,3,4,7,13
        String[] second = strArr[1].split(","); // 1,2,4,13,15

        Map<String, Integer> map = new HashMap<>();

        for (String s1 : first)
            map.put(s1, map.getOrDefault(s1, 0) + 1);

        for (String s2 : second)
            map.put(s2, map.getOrDefault(s2, 0) + 1);

        StringBuffer sb = new StringBuffer();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                sb.append(entry.getKey());
            }
        }
        char[] chars = sb.toString().toCharArray();
        Arrays.sort(chars);
        StringBuffer sortedString = new StringBuffer(new String(chars));
        return sortedString.toString();
    }

    public static void main(String[] args) {
        String[] strArr = {"1, 3, 4, 7, 13", "1, 2, 4, 13, 15"};
        System.out.println(findIntersection(strArr));
    }
}
