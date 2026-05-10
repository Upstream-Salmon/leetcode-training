package two_pointers.p0011_container_with_most_water;

public class SolutionItnit {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            int vertival = Math.min(height[right], height[left]);
            int area = (right - left) * vertival;
            maxArea = Math.max(maxArea, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
