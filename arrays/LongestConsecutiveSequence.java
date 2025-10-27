package arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    static int solution(int[] nums) {
        int n = nums.length;
        int longest = 1;
        if (n == 0) return 0;

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            if (set.contains(num - 1)) {
                continue;
            } else {
                int curr = num;
                int currSub = 1;

                while (set.contains(curr + 1)) {
                    curr++;
                    currSub++;
                }
                longest = Math.max(currSub, longest);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        int[] nums = {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6};
        System.out.println(solution(nums));
    }
}
