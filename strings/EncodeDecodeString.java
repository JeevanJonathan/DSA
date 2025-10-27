package strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeString {
    static String encodedString(List<String> strs) {
        StringBuffer sb = new StringBuffer();

        for (String s : strs) {
            sb.append(s);
            sb.append("#");
        }

        return sb.toString();
    }

    static List<String> decodeString(String result) {
        List<String> answer = new ArrayList<>();

        int start = 0;

        for (int i = 0; i < result.length(); i++) {
            if (result.charAt(i) == '#') {
                answer.add(result.substring(start, i));
                start = i + 1;
            }
        }

        return answer;
    }
    public static void main(String[] args) {
        String[] arr = {"ab", "xyz", "edf"};
        List<String> list = new ArrayList<>(Arrays.asList(arr));
        String result = (encodedString(list));
        System.out.println(result);
        System.out.println(decodeString(result));
    }
}
