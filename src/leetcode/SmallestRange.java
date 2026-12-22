package leetcode;

public class SmallestRange {
    public int smallestRangeI(int[] nums, int k) {
        int minVal = nums[0];
        int maxVal = nums[0];
        for (int num : nums) {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
        }
        int ans = (maxVal - k) - (minVal + k);
        return Math.max(ans, 0);
    }
}
