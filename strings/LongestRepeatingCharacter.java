package strings;

public class LongestRepeatingCharacter {

    static int findSolution(String str, int k) {
        int[] freq = new int[26];
        int left = 0, answer = 0, maxNum = 0;

        for (int right = 0; right < str.length(); right++) {
            maxNum = Math.max(maxNum, ++freq[str.charAt(right) - 'A']);

            if (((right - left + 1) - maxNum) > k) {
                freq[str.charAt(left) - 'A']--;
                left++;
            }

            answer = Math.max(answer, (right - left + 1));
        }

        return answer;
    }

    public static void main(String[] args) {
        String str = "ABADDDD";
        int k = 2;
        System.out.println(findSolution(str, k));
    }
}
