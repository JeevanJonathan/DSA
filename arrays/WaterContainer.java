package arrays;

public class WaterContainer {
    static int solution(int[] height) {
        int n = height.length;
        int left = 0, right = n - 1;
        int maxVal = 0;

        while (left < right) {
            int width = right - left;
            int area = Math.min(height[left], height[right]) * width;
            maxVal = Math.max(maxVal, area);

            if (height[left] <= height[right])
                left++;
            else
                right--;
        }
        return maxVal;
    }
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        //int[] height = {5, 3};
        System.out.println(solution(height));
    }
}
