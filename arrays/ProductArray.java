package arrays;

public class ProductArray {

    static void solution (int[] nums) {
        int n = nums.length;

        int[] result = new int[n];
        int prefix = 1, postfix = 1;

        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix = nums[i] * prefix;
        }

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * postfix;
            postfix = nums[i] * postfix;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        solution(arr);
    }
}
