package leetcode;

import java.util.Arrays;

public class LongestHarmoniousSubsequence {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int left = 0;
        int maxLan = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] - nums[left] > 1) {
                left++;
            }
            if (nums[i] - nums[left] == 1) {
                maxLan = Math.max(maxLan, i - left + 1);
            }
        }
        return maxLan;
    }
}
