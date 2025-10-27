package arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class KFrequentElements {

    static int[] solution(int[] arr, int k) {
        if (arr.length == k) return arr;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i : arr)
            map.put(i, map.getOrDefault(i, 0) + 1);

        Queue<Integer> queue = new PriorityQueue<>(
                (a, b) -> map.get(a) - map.get(b)
        );

        for (int i : map.keySet()) {
            queue.add(i);

            if (queue.size() > k)
                queue.poll();
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = queue.poll();
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;
        int[] result = new int[k];
        result = solution(arr, k);
        for (int i : result) {
            System.out.print(i + " ");
        }
    }
}
