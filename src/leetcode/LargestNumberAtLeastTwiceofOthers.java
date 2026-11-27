package leetcode;

public class LargestNumberAtLeastTwiceofOthers {
    public int dominantIndex(int[] nums) {
        int max1 = -1;
        int max2 = -1;
        int maxInd = -1;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int temp = nums[i];
            if (temp > max1) {
                max2 = max1;
                max1 = temp;
                maxInd = i;
            } else if (temp > max2) {
                max2 = temp;
            }
        }
        return max1 >= (max2 << 1) ? maxInd : -1;
    }
}
