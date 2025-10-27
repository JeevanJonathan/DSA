package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumTwo {
    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(solution(numbers, target)));
    }

    private static int[] solution(int[] numbers, int target) {
        int n = numbers.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int curr = target - numbers[i];
            if (map.containsKey(curr)) {
                return new int[] {map.get(curr) + 1, i + 1};
            } else {
                map.put(numbers[i], i);
            }
        }
        return new int[]{0};
    }
}
